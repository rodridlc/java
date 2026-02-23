package modelo;

public class Usuario {
    // 1. Atributos estáticos e de identificação
	// O ID SERÁ UTILIZADO COMO CHAVE ESTRANGEIRA PARA EVENTOS
    private static int contadorId = 1; 
    private int id; // <-- Declaração do id

    // 2. Atributos de dados
    private String nome;
    private String sobrenome;
    private String cpf;
    private char sexo;
    private String endereco;
    private String numeroendereco;
    private String compendereco;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;
    private String email;
    private String celular;
    private String empresa;
    private String cargo;

    // 3. Construtor (Geração automática do ID)
    public Usuario() {
        this.id = contadorId++;
    }

    // 4. Métodos para Sincronização de Persistência (Arquivo)
    public static void sincronizarContador(int proximoId) {
        contadorId = proximoId;
    }
    
    public void setId(int id) {
        this.id = id;
    }

    // 5. Getters e Setters
    public int getId() { return id; }
    
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public String getSobrenome() { return sobrenome; }
    public void setSobrenome(String sobrenome) { this.sobrenome = sobrenome; }

    public String getCpf() { return cpf; }
    public void setCpf(String cpf) { this.cpf = cpf; }

    public char getSexo() { return sexo; }
    public void setSexo(char sexo) { this.sexo = sexo; }

    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }

    public String getNumeroendereco() { return numeroendereco; }
    public void setNumeroendereco(String numeroendereco) { this.numeroendereco = numeroendereco; }

    public String getCompendereco() { return compendereco; }
    public void setCompendereco(String compendereco) { this.compendereco = compendereco; }

    public String getBairro() { return bairro; }
    public void setBairro(String bairro) { this.bairro = bairro; }

    public String getCidade() { return cidade; }
    public void setCidade(String cidade) { this.cidade = cidade; }

    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }

    public String getCep() { return cep; }
    public void setCep(String cep) { this.cep = cep; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getCelular() { return celular; }
    public void setCelular(String celular) { this.celular = celular; }

    public String getEmpresa() { return empresa; }
    public void setEmpresa(String empresa) { this.empresa = empresa; }

    public String getCargo() { return cargo; }
    public void setCargo(String cargo) { this.cargo = cargo; }
}