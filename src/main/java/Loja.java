import java.util.ArrayList;
public class Estoque {
    //ATRIBUTOS 
    private ArrayList<Camiseta>
            estoqueCamisetas;
    private ArrayList<Calca>
            estoqueCalcas;
    //CONSTRUTOR
    public Estoque(){
        this.estoqueCamisetas = new ArrayList<Camiseta>();
        this.estoqueCalcas = new ArrayList<Calca>();
    }
    
    //MÉTODO PARA BUSCAR CAMISETAS POR NOME
    public Camiseta buscarCamisetaPorNome(String nome){
        for(Camiseta c : estoqueCamisetas){
            if(c.getNome().equalsIgnoreCase(nome)){
                return c;
            }
        }
        return null;
    }
    
    
    //MÉTODO PARA CONSULTAR ESTOQUE DE CAMISETA 
    public void consultarEstoqueCamiseta(){
        System.out.println("---- Estoque de Caamisetas ----");
        if(estoqueCamisetas.isEmpty()){
            System.out.println("Nenhuma camiseta em estoque.");
        }
        else{
            for(Camiseta c : estoqueCamisetas){
                System.out.println(c.exibirDetalhes());
            }
        }
    }
    
    //MÉTODO PARA REPOR ESTOQUE DE CAMISETA
    public void reporEstoqueCamiseta(String nome, int quantidade){
        Camiseta c = buscarCamisetaPorNome(nome);
        if(c!=null){
            c.reporEstoque(quantidade);
        }else{
            System.out.println("Camiseta não encontrada em estoque.");
        }
    }

    //MÉTODO PARA ADD CALCA
    public void adicionarCalca(Calca calca){
        estoqueCalcas.add(calca);
        System.out.println("Camiseta "+calca.getNome()+" adicionada ao estoque.");
    }

        
    //MÉTODO PARA ADD CAMISETA
    public void adicionarCamiseta(Camiseta camiseta){
        estoqueCamisetas.add(camiseta);
        System.out.println("Camiseta "+camiseta.getNome()+" adicionada ao estoque.");
    }
    
    
    
    //MÉTODO PARA BUSCAR CALCAS POR NOME
    public Calca buscarCalcaPorNome(String nome){
        for(Calca c : estoqueCalcas){
            if(c.getNome().equalsIgnoreCase(nome)){
                return c;
            }
        }
        return null;
    }
    
    
    //MÉTODO PARA CONSULTAR ESTOQUE DE CALCA 
    public void consultarEstoqueCalca(){
        System.out.println("---- Estoque de Calca ----");
        if(estoqueCalcas.isEmpty()){
            System.out.println("Nenhuma calca em estoque.");
        }
        else{
            for(Calca c : estoqueCalcas ){
                System.out.println(c.exibirDetalhes());
            }
        }
    }
    
    //MÉTODO PARA REPOR ESTOQUE DE CALCA
    public void reporEstoqueCalca(String nome, int quantidade){
        Calca c = buscarCalcaPorNome(nome);
        if(c!=null){
            c.reporEstoque(quantidade);
        }else{
            System.out.println("Calca não encontrada em estoque.");
        }
    }
}