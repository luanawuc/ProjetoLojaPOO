public class Endereco {
// ATRIBUTOS

    private String rua;
    private int numero;
    private String bairro;
    private String cidade;
    private String estado;
    private String cep;

// CONSTRUTOR
    public Endereco(String rua, int numero, String bairro, String cidade, String estado, String cep) {
        this.rua = rua;
        this.numero = numero;
        this.bairro = bairro;
        this.cidade = cidade;
        this.estado = estado;
        this.cep = cep;
    }

// GETTER E SETTER
    public String getRua() {
        return rua;
    }

    public void setRua(String rua) {
        this.rua = rua;
    }

    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getCidade() {
        return cidade;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

// MÉTODO PARA EXIBIR INFORMAÇÕES
    public String exibirDetalhes() {
        return "Rua: " + rua + ", Nº: " + numero + ", Bairro: " + bairro
                + ", Cidade: " + cidade + ", Estado: " + estado + ", CEP: " + cep;
    }
}
