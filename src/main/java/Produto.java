
public abstract class Produto {
//ATRIBUTOS

    protected String nome;
    protected double preco;
    protected String tamanho;
    protected int quantidadeEstoque;

//CONSTRUTOR
    public Produto(String nome, double preco, String tamanho, int quantidadeEstoque) {
        this.nome = nome;
        this.preco = preco;
        this.tamanho = tamanho;
        this.quantidadeEstoque = quantidadeEstoque;
    }

//GETTER E SETTER
    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        this.preco = preco;
    }

    public String getTamanho() {
        return tamanho;
    }

    public void setTamanho(String tamanho) {
        this.tamanho = tamanho;
    }

    public int getQuantidadeEstoque() {
        return quantidadeEstoque;
    }

    public void setQuantidadeEstoque(int quantidadeEstoque) {
        this.quantidadeEstoque = quantidadeEstoque;
    }

//METODO PARA DIMINUIR ESTOQUE
    public boolean diminiurEstoque(int quantidade) {
        if (quantidade > 0 && quantidade <= this.quantidadeEstoque) {
            int novoEstoque = this.quantidadeEstoque - quantidade;
            this.setQuantidadeEstoque(novoEstoque);
        } else {
            System.out.println("Erro: quantidade deve ser maior que zero.");
            return false;
        }
        return false;
    }
//METODO PARA REPOR ESTOQUE

    public void reporEstoque(int quantidade) {
        if (quantidade > 0) {
            int novoEstoque = this.quantidadeEstoque + quantidade;
            this.setQuantidadeEstoque(novoEstoque);
        } else {
            System.out.println("Erro: a quantidade deve ser maior que zero.");
        }
    }

//METODO PARA EXIBIR DETALHES
    public String exibirDetalhes() {
        return "Produto: " + nome + ", Preco: R$" + String.format("%.2f", preco) + ", Tamanho: " + tamanho + ", Estoque: " + quantidadeEstoque;
    }
}
