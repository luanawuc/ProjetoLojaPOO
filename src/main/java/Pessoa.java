public abstract class Pessoa {
//ATRUBUTOS

    protected String nome;
    protected String cpf;
    protected Endereco endereco; //COMPOSIÇÃO - PESSOA "TEM UM ENDERECO"

//CONSTRUTOR
    public Pessoa(String nome, String cpf, Endereco endereco) {
        this.nome = nome;
        this.cpf = cpf;
        this.endereco = endereco;
    }

//GETTES E SETTER
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Endereco getEndereco() {
        return endereco;
    }

    public void setEndereco(Endereco endereco) {
        this.endereco = endereco;
    }

//EXEBIR DETELHES
    public String exibirDetalhes() {
        return "Nome: " + nome + ", CPF: " + cpf + ", Enderco: " + endereco.exibirDetalhes();
    }

}
