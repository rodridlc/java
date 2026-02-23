package controle;

import modelo.Usuario;
import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class UsuarioControle {
    private List<Usuario> listaUsuarios = new ArrayList<>();
    private final String CAMINHO_ARQUIVO = "data/cadastroUsuarios.txt";

    public UsuarioControle() {
        // Ao iniciar o controle, ele lê o arquivo para a memória
        carregarDoArquivo();
    }

    // --- MÉTODOS DE AÇÃO (Ponte entre Tela e Dados) ---

    public void salvar(Usuario u) {
        listaUsuarios.add(u);
        salvarNoArquivo();
    }

    public boolean remover(int id) {
        boolean removido = listaUsuarios.removeIf(u -> u.getId() == id);
        if (removido) {
            salvarNoArquivo(); // Atualiza o arquivo após deletar
        }
        return removido;
    }

    public List<Usuario> listarTodos() {
        return listaUsuarios;
    }

    public List<Usuario> pesquisar(String termo) {
        String t = termo.toLowerCase();
        return listaUsuarios.stream()
            .filter(u -> u.getNome().toLowerCase().contains(t) || 
                         u.getSobrenome().toLowerCase().contains(t) || 
                         u.getCpf().contains(t))
            .collect(Collectors.toList());
    }

    public Usuario buscarPorId(int id) {
        return listaUsuarios.stream().filter(u -> u.getId() == id).findFirst().orElse(null);
    }

    // --- PERSISTÊNCIA (Escrita e Leitura) ---

    private void salvarNoArquivo() {
        // O try-with-resources fecha o FileWriter e o PrintWriter automaticamente
        try (PrintWriter writer = new PrintWriter(new FileWriter(CAMINHO_ARQUIVO))) {
            for (Usuario u : listaUsuarios) {
                writer.println(
                    u.getId() + ";" +             // 0
                    u.getNome() + ";" +           // 1
                    u.getSobrenome() + ";" +      // 2
                    u.getCpf() + ";" +            // 3
                    u.getSexo() + ";" +           // 4
                    u.getEndereco() + ";" +       // 5
                    u.getNumeroendereco() + ";" + // 6
                    u.getCompendereco() + ";" +   // 7
                    u.getBairro() + ";" +         // 8
                    u.getCidade() + ";" +         // 9
                    u.getEstado() + ";" +         // 10
                    u.getCep() + ";" +            // 11
                    u.getEmail() + ";" +          // 12
                    u.getCelular() + ";" +        // 13
                    u.getEmpresa() + ";" +        // 14
                    u.getCargo()                  // 15
                );
            }
        } catch (IOException e) {
            System.err.println("Erro ao gravar no arquivo: " + e.getMessage());
        }
    }

    private void carregarDoArquivo() {
        File arquivo = new File(CAMINHO_ARQUIVO);
        if (!arquivo.exists()) return;

        int maiorIdEncontrado = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(arquivo))) {
            String linha;
            while ((linha = reader.readLine()) != null) {
                String[] dados = linha.split(";");
                
                // Verificamos se a linha tem todos os campos para evitar erros
                if (dados.length >= 16) {
                    Usuario u = new Usuario();
                    
                    int idArquivo = Integer.parseInt(dados[0]);
                    u.setId(idArquivo); // Sobrescreve o ID gerado pelo construtor
                    
                    u.setNome(dados[1]);
                    u.setSobrenome(dados[2]);
                    u.setCpf(dados[3]);
                    u.setSexo(dados[4].charAt(0));
                    u.setEndereco(dados[5]);
                    u.setNumeroendereco(dados[6]);
                    u.setCompendereco(dados[7]);
                    u.setBairro(dados[8]);
                    u.setCidade(dados[9]);
                    u.setEstado(dados[10]);
                    u.setCep(dados[11]);
                    u.setEmail(dados[12]);
                    u.setCelular(dados[13]);
                    u.setEmpresa(dados[14]);
                    u.setCargo(dados[15]);

                    listaUsuarios.add(u);

                    if (idArquivo > maiorIdEncontrado) {
                        maiorIdEncontrado = idArquivo;
                    }
                }
            }
            // Ajusta o contador global para que o próximo 'new Usuario()' não duplique IDs
            Usuario.sincronizarContador(maiorIdEncontrado + 1);

        } catch (IOException e) {
            System.err.println("Erro ao carregar arquivo: " + e.getMessage());
        }
    }
}