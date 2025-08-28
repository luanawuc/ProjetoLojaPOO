import java.util.Scanner;

public class ProjetoExemplo_2B {

    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Loja loja = new Loja();
        int opcao;
        
        do{
            exibirMenu();
            opcao = scanner.nextInt();
            scanner.nextLine(); // limpa o buffer do scanner
            
            switch(opcao){
                case 1: cadastrarCliente(loja); break;
                case 2: cadastrarFuncionario(loja); break;
                case 3: cadastrarCamiseta(loja); break;
                case 4: cadastrarCalca(loja); break;
                case 5: realizarVenda(loja); break;
                case 6: loja.consultarEstoqueCamisetas(); break;
                case 7: loja.consultarEstoqueCalcas(); break;
                case 8: reporEstoqueCamiseta(loja); break;
                case 9: reporEstoqueCalca(loja); break;
                case 10: loja.listarClientes(); break;
                case 11: loja.listarFuncionarios(); break;
                case 12: loja.listarVendas(); break;
                case 13: System.out.println("Saindo do Sistema"); break;
                default: System.out.println("Opcao Invalida");
            }
            if(opcao!=13){
                System.out.println("Pressione enter para continuar");
            }
            
        }while(opcao!=13);
        scanner.close();

    }

    private static void exibirMenu() {
        System.out.println("===Menu da Loja de Roupas===");
        System.out.println("1 - Cadastrar Cliente");
        System.out.println("2 - Cadastrar Funcionario");
        System.out.println("3 - Cadastrar Camiseta no Estoque");
        System.out.println("4 - Cadastrar Calca no Estoque");
        System.out.println("5 - Realizar Venda");
        System.out.println("6 - Consultar no Estoque de Camisetas");
        System.out.println("7 - Consultar no Estoque de Calcas");
        System.out.println("8 - Repor Estoque de Camiseta");
        System.out.println("9 - Repor Estoque de Calca");
        System.out.println("10 - Listar Clientes");
        System.out.println("11 - Listar Funcionarios");
        System.out.println("12 - Listar Vendas");
        System.out.println("13 - Sair");
        System.out.println("Escolha um opcao BB!");
    }

    private static Endereco coletarDadosEndereco() {
        System.out.println("Rua:");
        String rua = scanner.nextLine();
        System.out.println("Numero:   ");
        int numero = scanner.nextInt();
        System.out.println("Bairro:   ");
        String bairro = scanner.nextLine();
        System.out.println("Cidade:   ");
        String cidade = scanner.nextLine();
        System.out.println("Estado:   ");
        String estado = scanner.nextLine();
        System.out.println("CEP:   ");
        String cep = scanner.nextLine();
        return new Endereco(rua, numero, bairro, cidade, estado, cep);
    }

    private static void cadastrarCliente(Loja loja) {
        System.out.println("---Cadastro de Cliente---");
        System.out.println("Nome:   ");
        String nome = scanner.nextLine();
        System.out.println("CPF:   ");
        String cpf = scanner.nextLine();
        Endereco endereco = coletarDadosEndereco();
        loja.cadastrarCliente(nome, cpf, endereco.getRua(), endereco.getNumero(), endereco.getBairro(), endereco.getCidade(), endereco.getEstado(), endereco.getCep());
    }

    private static void cadastrarFuncionario(Loja loja) {
        System.out.println("Cadastro de Funcionario");
        System.out.println("Nome:  ");
        String nome = scanner.nextLine();
        System.out.println("CPF:  ");
        String cpf = scanner.nextLine();
        Endereco endereco = coletarDadosEndereco();
        System.out.println("Cargo:  ");
        String cargo = scanner.nextLine();
        System.out.println("Salario: R$");
        double salario = scanner.nextDouble();
        scanner.nextLine();
        loja.CadastrarFuncionario(nome, cpf, endereco.getRua(), endereco.getNumero(), endereco.getBairro(), endereco.getCidade(), endereco.getEstado(), endereco.getCep(), cargo, salario);
    }

    private static void cadastrarCamiseta(Loja loja) {
        System.out.println("Cadastro de Camiseta ");
        System.out.println("Nome da Camiseta:  ");
        String nome = scanner.nextLine();
        System.out.println("Preco: R$");
        double preco = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Tamanho:  ");
        String tamanho = scanner.nextLine();
        System.out.println("Quantidade em estoque:  ");
        int qtd = scanner.nextInt();
        scanner.nextLine();
        loja.CadastrarCamiseta(nome, preco, tamanho, qtd);

    }

    private static void cadastrarCalca(Loja loja) {
        System.out.println("Cadastro de Calca ");
        System.out.println("Nome da Calca:  ");
        String nome = scanner.nextLine();
        System.out.println("Preco: R$");
        double preco = scanner.nextDouble();
        scanner.nextLine();
        System.out.println("Tamanho:  ");
        String tamanho = scanner.nextLine();
        System.out.println("Quantidade em estoque:  ");
        int qtd = scanner.nextInt();
        scanner.nextLine();
        loja.CadastrarCalca(nome, preco, tamanho, qtd);

    }
    //REALIZAR VENDAS 
    private static void reporEstoqueCamiseta(Loja loja){
        System.out.println("Repor Estoque de Camiseta");
        System.out.println("Nome da Camiseta:  ");
        String nome = scanner.nextLine();
        System.out.println("Quantidade a repor:  ");
        int qtd = scanner.nextInt();
        scanner.nextLine();
        loja.reporEstoqueCamiseta(nome, qtd);
    }
    
    private static void reporEstoqueCalca(Loja loja){
        System.out.println("Repor Estoque de Calca");
        System.out.println("Nome da Calca:  ");
        String nome = scanner.nextLine();
        System.out.println("Quantidade a repor:  ");
        int qtd = scanner.nextInt();
        scanner.nextLine();
        loja.reporEstoqueCalca(nome, qtd);
    }
    
    private static void realizarVenda(Loja loja){
        System.out.println("Realizar Nova Venda");
        System.out.println("CPF do Cliente:   ");
        String cpfCliente = scanner.nextLine();
        Cliente cliente = loja.buscarClientePorCpf(cpfCliente);
        if(cliente==null){
            System.out.println("Erro: Cliente com CPF"+cpfCliente+ " nao encontrado.");
            return;
        }
        //REALIZAR PELO FUNCIONARIO 
        System.out.println("CPF do Funcionario:   ");
        String cpfFuncionario = scanner.nextLine();
        Funcionario funcionario = loja.buscarFuncionarioPorCpf(cpfFuncionario);
        if(funcionario==null){
            System.out.println("Erro: Funcionario com CPF"+cpfFuncionario+ " nao encontrado.");
            return;
        }
        
          Venda venda = new Venda(cliente, funcionario);
          String continuar;
          do{
              System.out.println("Adicionar item na compra 1 - Camiseta, 2 - Calca: ");
              int tipoProduto = scanner.nextInt();
              scanner.nextLine();
              if(tipoProduto==1){
                  System.out.println("Nome da Camiseta:  ");
                  String nomeCamiseta = scanner.nextLine();
                  Camiseta camiseta = loja.buscarCamisetaPorNome(nomeCamiseta);
                  
                  if(camiseta!=null){
                      System.out.println("Digite a quantidade:  ");
                      int qtd = scanner.nextInt();
                      scanner.nextLine();
                      venda.adicionarCamiseta(camiseta, qtd);
                      
                  }else{
                      System.out.println("Erro: Camiseta nao encontrada em estoque.");
                  }
              }else if(tipoProduto==2){
                        System.out.println("Nome da Calca:  ");
                  String nomeCalca = scanner.nextLine();
                  Calca calca = loja.buscarCalcaPorNome(nomeCalca);
                  
                  if(calca!=null){
                      System.out.println("Digite a quantidade:  ");
                      int qtd = scanner.nextInt();
                      scanner.nextLine();
                      venda.adicionarCalca(calca, qtd);
                      
                  }else{
                      System.out.println("Erro: Calca nao encontrada em estoque.");
                  }
              }else{
                  System.out.println("Opcao de produto invalida");
              }
                  System.out.println("Adicionar outro produto? (s/n)");
                  continuar = scanner.nextLine();
          }while(continuar.equalsIgnoreCase("s"));
    }  

}
