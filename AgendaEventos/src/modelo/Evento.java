package modelo;

import java.util.ArrayList;
import java.util.List;

public class Evento {
    // Atributos de controle e identificação
    private static int contadorId = 1;
    private int id;
    
    // Atributos de dados do evento
    private String nome;
    private String endereco;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;
    private String data; // Formato DD/MM/AAAA
    private String hora; // Formato HH:MM
    private String categoria; // festa, evento esportivo, show, palestra, reunião, lazer
    private String descricao;
    
    // Lista de IDs de Usuários (Chave Estrangeira)
    private List<Integer> idsParticipantes;

    // Construtor
    public Evento() {
        this.id = contadorId++;
        this.idsParticipantes = new ArrayList<>();
    }

    // Métodos para Sincronização de Persistência (Arquivo)
    public static void sincronizarContador(int proximoId) {
        contadorId = proximoId;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Getters e Setters
    public int getId() { return id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }

    public String getData() { return data; }
    public void setData(String data) { this.data = data; }

    public String getHora() { return hora; }
    public void setHora(String hora) { this.hora = hora; }

    public String getCategoria() { return categoria; }
    public void setCategoria(String categoria) { this.categoria = categoria; }

    public String getDescricao() { return descricao; }
    public void setDescricao(String descricao) { this.descricao = descricao; }

    public List<Integer> getIdsParticipantes() {
        return idsParticipantes;
    }

    public void setIdsParticipantes(List<Integer> idsParticipantes) {
        this.idsParticipantes = idsParticipantes;
    }
}