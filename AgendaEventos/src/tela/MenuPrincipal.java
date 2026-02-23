package tela;

import controle.UsuarioControle;
import controle.EventoControle;
import modelo.Usuario;
import modelo.Evento;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;
import java.util.List;
import java.util.stream.Collectors;

public class MenuPrincipal {
    private UsuarioControle userCtrl;
    private EventoControle eventCtrl;
    private Scanner scanner;
    private DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

    public MenuPrincipal(UsuarioControle u, EventoControle e) {
        this.userCtrl = u;
        this.eventCtrl = e;
        this.scanner = new Scanner(System.in);
    }

    public void exibir() {
        int opcao = -1;
        while (opcao != 0) {
            System.out.println("\n==================================");
            System.out.println("   SISTEMA DE GESTÃO INTEGRADA");
            System.out.println("==================================");
            System.out.println("1 - GERENCIAR USUÁRIOS");
            System.out.println("2 - GERENCIAR EVENTOS");
            System.out.println("3 - PESQUISAR USUÁRIO");
            System.out.println("4 - PESQUISAR EVENTO");
            System.out.println("0 - SAIR");
            System.out.print("Escolha: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());
                switch (opcao) {
                    case 1 -> submenuUsuarios();
                    case 2 -> submenuEventos();
                    case 3 -> telaPesquisaUsuario();
                    case 4 -> telaPesquisaEvento();
                    case 0 -> System.out.println("Encerrando...");
                }
            } catch (Exception ex) {
                System.out.println("Opção inválida.");
            }
        }
    }

    private void submenuUsuarios() {
        System.out.println("\n[MENU USUÁRIOS]\n1-Cadastrar novo Usuário\n2-Listar todos os Usuários\n3-Exibir Detalhes (Ficha/Eventos/Ações)\n0-Voltar");
        try {
            int op = Integer.parseInt(scanner.nextLine());
            if (op == 1) telaCadastroUsuario();
            else if (op == 2) telaListagemUsuarios();
            else if (op == 3) telaDetalhesUsuario();
        } catch (Exception e) { System.out.println("Opção inválida."); }
    }

    private void telaCadastroUsuario() {
        Usuario u = new Usuario();
        System.out.println("\n--- CADASTRO DE USUÁRIO ---");
        u.setNome(solicitarTextoObrigatorio("Nome"));
        u.setSobrenome(solicitarTextoObrigatorio("Sobrenome"));
        
        String cpf;
        do {
            System.out.print("CPF (11 dígitos): ");
            cpf = scanner.nextLine().replaceAll("\\D", ""); 
            if (cpf.length() != 11) System.out.println("CPF inválido.");
        } while (cpf.length() != 11);
        u.setCpf(cpf);

        char s;
        do {
            System.out.print("Sexo (M/F): ");
            String in = scanner.nextLine().toUpperCase();
            s = in.isEmpty() ? ' ' : in.charAt(0);
        } while (s != 'M' && s != 'F');
        u.setSexo(s);

        u.setEmail(solicitarTextoObrigatorio("E-mail"));
        u.setCelular(solicitarTextoObrigatorio("Celular"));
        u.setEndereco(solicitarTextoObrigatorio("Endereço"));
        u.setNumeroendereco(solicitarTextoObrigatorio("Número"));
        System.out.print("Complemento: "); u.setCompendereco(scanner.nextLine());
        u.setBairro(solicitarTextoObrigatorio("Bairro"));
        u.setCidade(solicitarTextoObrigatorio("Cidade"));
        u.setEstado(solicitarTextoObrigatorio("Estado (UF)"));
        u.setCep(solicitarTextoObrigatorio("CEP"));
        u.setEmpresa(solicitarTextoObrigatorio("Empresa"));
        u.setCargo(solicitarTextoObrigatorio("Cargo"));
        
        userCtrl.salvar(u);
        System.out.println("✔ Usuário salvo!");
    }

    private void telaDetalhesUsuario() {
        System.out.print("\nDigite o ID do Usuário: ");
        try {
            int userId = Integer.parseInt(scanner.nextLine());
            Usuario u = userCtrl.buscarPorId(userId);

            if (u != null) {
                System.out.println("\n==============================================");
                System.out.println("           FICHA COMPLETA DO USUÁRIO          ");
                System.out.println("==============================================");
                System.out.println("ID: " + u.getId() + " | Nome: " + u.getNome() + " " + u.getSobrenome());
                System.out.println("CPF: " + u.getCpf() + " | Sexo: " + u.getSexo());
                System.out.println("Contato: " + u.getEmail() + " | " + u.getCelular());
                System.out.println("Endereço: " + u.getEndereco() + ", " + u.getNumeroendereco() + " (" + u.getBairro() + ")");
                System.out.println("Cidade: " + u.getCidade() + "-" + u.getEstado() + " | CEP: " + u.getCep());
                System.out.println("Profissional: " + u.getCargo() + " na " + u.getEmpresa());
                
                System.out.println("\n--- EVENTOS QUE ESTE USUÁRIO PARTICIPA ---");
                List<Evento> eventosDoUser = eventCtrl.listarTodos().stream()
                        .filter(ev -> ev.getIdsParticipantes().contains(userId))
                        .collect(Collectors.toList());

                if (eventosDoUser.isEmpty()) {
                    System.out.println("Nenhum evento cadastrado para este usuário.");
                } else {
                    for (Evento ev : eventosDoUser) {
                        System.out.printf("  • [ID: %d] %s (%s às %s)\n", ev.getId(), ev.getNome(), ev.getData(), ev.getHora());
                    }
                }
                System.out.println("==============================================");

                System.out.println("\n[1] Participar de Evento | [2] Cancelar Participação | [3] Deletar Usuário | [0] Voltar");
                System.out.print("Escolha: ");
                int op = Integer.parseInt(scanner.nextLine());

                if (op == 1) {
                    System.out.print("ID do Evento para entrar: ");
                    int evId = Integer.parseInt(scanner.nextLine());
                    if (eventCtrl.buscarPorId(evId) != null) {
                        eventCtrl.adicionarParticipante(evId, userId);
                        System.out.println("✔ Participação confirmada!");
                    } else System.out.println("Evento não encontrado.");
                } 
                else if (op == 2) {
                    System.out.print("ID do Evento para sair: ");
                    int evId = Integer.parseInt(scanner.nextLine());
                    eventCtrl.removerParticipante(evId, userId);
                    System.out.println("✔ Participação cancelada.");
                }
                else if (op == 3) {
                    System.out.print("Confirmar deleção de " + u.getNome() + "? (S/N): ");
                    if (scanner.nextLine().equalsIgnoreCase("S")) {
                        userCtrl.remover(userId);
                        System.out.println("✔ Usuário removido.");
                    }
                }
            } else {
                System.out.println(">> Usuário não encontrado.");
            }
        } catch (Exception e) { System.out.println("Erro na entrada."); }
    }

    private void submenuEventos() {
        System.out.println("\n[MENU EVENTOS]\n1-Cadastrar novo Evento\n2-Listar todos os Eventos\n3-Listar por Categoria\n4-Listar Eventos Futuros/Passados\n5-Gerenciar Evento (Detalhes/Participantes)\n0-Voltar");
        try {
            int op = Integer.parseInt(scanner.nextLine());
            switch (op) {
                case 1 -> telaCadastroEvento();
                case 2 -> telaListagemEventos(eventCtrl.listarTodos());
                case 3 -> {
                    System.out.print("Categoria: ");
                    telaListagemEventos(eventCtrl.listarPorCategoria(scanner.nextLine()));
                }
                case 4 -> {
                    System.out.println("1-Futuros | 2-Passados");
                    int esc = Integer.parseInt(scanner.nextLine());
                    if (esc == 1) telaListagemEventos(eventCtrl.listarFuturos());
                    else telaListagemEventos(eventCtrl.listarPassados());
                }
                case 5 -> telaDetalhesEvento();
            }
        } catch (Exception e) { System.out.println("Erro na opção."); }
    }

    private void telaCadastroEvento() {
        Evento e = new Evento();
        System.out.println("\n--- NOVO EVENTO ---");
        e.setNome(solicitarTextoObrigatorio("Nome do Evento"));
        e.setData(solicitarDataValida());
        e.setHora(solicitarHoraValida());
        e.setCategoria(solicitarCategoriaValida());
        e.setEndereco(solicitarTextoObrigatorio("Endereço"));
        e.setBairro(solicitarTextoObrigatorio("Bairro"));
        e.setCidade(solicitarTextoObrigatorio("Cidade"));
        e.setEstado(solicitarTextoObrigatorio("Estado (UF)"));
        e.setCep(solicitarTextoObrigatorio("CEP"));
        System.out.print("Descrição (Opcional): "); e.setDescricao(scanner.nextLine());
        eventCtrl.salvar(e);
        System.out.println("✔ Evento cadastrado!");
    }

    private void telaDetalhesEvento() {
        System.out.print("\nID do Evento: ");
        try {
            int id = Integer.parseInt(scanner.nextLine());
            Evento e = eventCtrl.buscarPorId(id);
            if (e != null) {
                System.out.println("\n--- DETALHES DO EVENTO ---");
                System.out.println("Nome: " + e.getNome() + " | Data: " + e.getData() + " às " + e.getHora());
                System.out.println("Local: " + e.getEndereco() + ", " + e.getCidade() + "-" + e.getEstado());
                System.out.println("Participantes confirmados:");
                for (Integer uid : e.getIdsParticipantes()) {
                    Usuario u = userCtrl.buscarPorId(uid);
                    System.out.println(" - " + (u != null ? u.getNome() + " (ID: "+uid+")" : "ID " + uid + " (Removido)"));
                }
                System.out.println("\n[1] Incluir Participante | [2] Excluir Participante | [3] Deletar Evento | [0] Voltar");
                int op = Integer.parseInt(scanner.nextLine());
                if (op == 1) {
                    System.out.print("ID do Usuário: ");
                    int uid = Integer.parseInt(scanner.nextLine());
                    if (userCtrl.buscarPorId(uid) != null) eventCtrl.adicionarParticipante(id, uid);
                } else if (op == 2) {
                    System.out.print("ID do Usuário: ");
                    int uid = Integer.parseInt(scanner.nextLine());
                    eventCtrl.removerParticipante(id, uid);
                } else if (op == 3) {
                    eventCtrl.remover(id);
                }
            } else System.out.println("Evento não encontrado.");
        } catch (Exception ex) { System.out.println("Erro."); }
    }

    private String solicitarDataValida() {
        while (true) {
            System.out.print("Data (DD/MM/AAAA): ");
            String data = scanner.nextLine();
            if (data.matches("^[0-9]{2}/[0-9]{2}/[0-9]{4}$")) {
                try {
                    LocalDate.parse(data, dtf);
                    return data;
                } catch (Exception e) { System.out.println("Data inválida."); }
            } else System.out.println("Use DD/MM/AAAA.");
        }
    }

    private String solicitarCategoriaValida() {
        String[] permitidas = {"festa", "evento esportivo", "show", "palestra", "reunião", "lazer"};
        while (true) {
            System.out.println("Categorias: [festa, evento esportivo, show, palestra, reuniâo, lazer]");
            String cat = scanner.nextLine().toLowerCase().trim();
            for (String p : permitidas) if (p.equals(cat)) return cat;
            System.out.println("Categoria inválida.");
        }
    }
    
    private String solicitarTextoObrigatorio(String campo) {
        while (true) {
            System.out.print(campo + ": ");
            String entrada = scanner.nextLine().trim();
            if (!entrada.isEmpty()) return entrada;
            System.out.println("Campo obrigatório.");
        }
    }
    
    private String solicitarHoraValida() {
        while (true) {
            System.out.print("Hora (HH:MM): ");
            String hora = scanner.nextLine().trim();
            if (hora.matches("^([01]?[0-9]|2[0-3]):[0-5][0-9]$")) return hora;
            System.out.println("Hora inválida.");
        }
    }

    private void telaListagemUsuarios() {
        System.out.println("\n--- LISTA DE USUÁRIOS ---");
        for (Usuario u : userCtrl.listarTodos()) {
            System.out.printf("ID: %d | %s %s | CPF: %s\n", u.getId(), u.getNome(), u.getSobrenome(), u.getCpf());
        }
    }

    private void telaListagemEventos(List<Evento> lista) {
        if (lista.isEmpty()) System.out.println("Nenhum evento.");
        else for (Evento e : lista) System.out.printf("ID: %d | %s | %s | %s\n", e.getId(), e.getNome(), e.getData(), e.getCategoria());
    }

    private void telaPesquisaUsuario() {
        System.out.print("Busca (Nome/CPF): ");
        String t = scanner.nextLine();
        List<Usuario> resultados = userCtrl.pesquisar(t);

        if (resultados.isEmpty()) {
            System.out.println(">> Nenhum usuário encontrado com o termo: " + t);
        } else {
            System.out.println("\n--- RESULTADOS DA BUSCA ---");
            for (Usuario u : resultados) {
                System.out.println("ID: " + u.getId() + " - " + u.getNome() + " " + u.getSobrenome());
            }
        }
    }

    private void telaPesquisaEvento() {
        System.out.print("Busca (Nome/Categoria): ");
        String t = scanner.nextLine();
        List<Evento> resultados = eventCtrl.pesquisarEvento(t);

        if (resultados.isEmpty()) {
            System.out.println(">> Nenhum evento encontrado com o termo: " + t);
        } else {
            System.out.println("\n--- RESULTADOS DA BUSCA ---");
            telaListagemEventos(resultados);
        }
    }
}