public class Calca extends Produto {
    
    public Calca(String nome, double preco, String tamanho, int quantidadeEstoque) {
        super(nome, preco, tamanho, quantidadeEstoque);
    }
    //EXIBIR DETALHES
    public String exibirDetalhes(){
        return "Calca: "+super.exibirDetalhes();
    }
}