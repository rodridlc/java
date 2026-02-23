package controle;

import modelo.Evento;
import java.io.*;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EventoControle {
    private List<Evento> listaEventos = new ArrayList<>();
    private final String CAMINHO_ARQUIVO = "data/events.data";
    private DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public EventoControle() {
        carregarDoArquivo();
    }

    // --- MÉTODOS DE AÇÃO ---

    public void salvar(Evento e) {
        // Se o evento já existe na lista (mesmo ID), ele será atualizado
        // Caso contrário, adicionará um novo
        if (!listaEventos.contains(e)) {
            listaEventos.add(e);
        }
        salvarNoArquivo();
    }

    public boolean remover(int id) {
        boolean removido = listaEventos.removeIf(e -> e.getId() == id);
        if (removido) {
            salvarNoArquivo();
        }
        return removido;
    }

    public Evento buscarPorId(int id) {
        return listaEventos.stream()
                .filter(e -> e.getId() == id)
                .findFirst()
                .orElse(null);
    }

    // --- GESTÃO DE PARTICIPANTES (CHAVE ESTRANGEIRA) ---

    public void adicionarParticipante(int idEvento, int idUsuario) {
        Evento e = buscarPorId(idEvento);
        if (e != null) {
            if (!e.getIdsParticipantes().contains(idUsuario)) {
                e.getIdsParticipantes().add(idUsuario);
                salvarNoArquivo();
            }
        }
    }

    public void removerParticipante(int idEvento, int idUsuario) {
        Evento e = buscarPorId(idEvento);
        if (e != null) {
            if (e.getIdsParticipantes().remove(Integer.valueOf(idUsuario))) {
                salvarNoArquivo();
            }
        }
    }

    // --- FILTROS E PESQUISAS ---

    public List<Evento> listarTodos() {
        return new ArrayList<>(listaEventos);
    }

    public List<Evento> pesquisarEvento(String termo) {
        String t = termo.toLowerCase();
        return listaEventos.stream()
            .filter(e -> e.getNome().toLowerCase().contains(t) || 
                         e.getCategoria().toLowerCase().contains(t))
            .collect(Collectors.toList());
    }

    public List<Evento> listarPorCategoria(String categoria) {
        return listaEventos.stream()
            .filter(e -> e.getCategoria().equalsIgnoreCase(categoria.trim()))
            .collect(Collectors.toList());
    }

    public List<Evento> listarFuturos() {
        LocalDate hoje = LocalDate.now();
        return listaEventos.stream()
            .filter(e -> !LocalDate.parse(e.getData(), fmt).isBefore(hoje))
            .collect(Collectors.toList());
    }

    public List<Evento> listarPassados() {
        LocalDate hoje = LocalDate.now();
        return listaEventos.stream()
            .filter(e -> LocalDate.parse(e.getData(), fmt).isBefore(hoje))
            .collect(Collectors.toList());
    }

    public List<Evento> listarPorMesAno(int mes, int ano) {
        return listaEventos.stream()
            .filter(e -> {
                LocalDate data = LocalDate.parse(e.getData(), fmt);
                return data.getMonthValue() == mes && data.getYear() == ano;
            })
            .collect(Collectors.toList());
    }

    // --- PERSISTÊNCIA EM ARQUIVO ---

    private void salvarNoArquivo() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(CAMINHO_ARQUIVO))) {
            for (Evento e : listaEventos) {
                // Converte a lista [1, 2, 3] em String "1,2,3"
                String idsPart = e.getIdsParticipantes().stream()
                        .map(String::valueOf)
                        .collect(Collectors.joining(","));

                writer.println(
                    e.getId() + ";" +           // 0
                    e.getNome() + ";" +         // 1
                    e.getEndereco() + ";" +     // 2
                    e.getBairro() + ";" +       // 3
                    e.getCidade() + ";" +       // 4
                    e.getEstado() + ";" +       // 5
                    e.getCep() + ";" +          // 6
                    e.getData() + ";" +         // 7
                    e.getHora() + ";" +         // 8
                    e.getCategoria() + ";" +    // 9
                    e.getDescricao() + ";" +    // 10
                    (idsPart.isEmpty() ? "null" : idsPart) // 11
                );
            }
        } catch (IOException ex) {
            System.err.println("Erro ao salvar arquivo de eventos: " + ex.getMessage());
        }
    }

    private void carregarDoArquivo() {
        File arquivo = new File(CAMINHO_ARQUIVO);
        if (!arquivo.exists()) return;

        listaEventos.clear();
        int maiorId = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] dados = linha.split(";");
                if (dados.length >= 12) {
                    Evento e = new Evento();
                    int idArq = Integer.parseInt(dados[0]);
                    e.setId(idArq);
                    e.setNome(dados[1]);
                    e.setEndereco(dados[2]);
                    e.setBairro(dados[3]);
                    e.setCidade(dados[4]);
                    e.setEstado(dados[5]);
                    e.setCep(dados[6]);
                    e.setData(dados[7]);
                    e.setHora(dados[8]);
                    e.setCategoria(dados[9]);
                    e.setDescricao(dados[10]);

                    // Recupera a lista de IDs de participantes
                    if (!dados[11].equalsIgnoreCase("null")) {
                        String[] ids = dados[11].split(",");
                        for (String idStr : ids) {
                            e.getIdsParticipantes().add(Integer.parseInt(idStr.trim()));
                        }
                    }

                    listaEventos.add(e);
                    if (idArq > maiorId) maiorId = idArq;
                }
            }
            // Sincroniza o contador da classe modelo
            Evento.sincronizarContador(maiorId + 1);

        } catch (IOException | NumberFormatException ex) {
            System.err.println("Erro ao carregar arquivo de eventos: " + ex.getMessage());
        }
    }
}