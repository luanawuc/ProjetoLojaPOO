public interface ICadastro {
    //QUATRO CONTATOS
    //CADASTRAR CLIENTE
    void CadastrarCliente(String nome, String cpf, String rua, int numero, String bairro, String cidade, String estado, String cep);
    //CADASTRAR FUNCIONARIO
    void CadastrarFuncionario(String nome, String cpf, String rua, int numero, String bairro, String cidade, String estado, String cep, String cargo, double salario);
    //CADASTRAR CAMISETA 
    void CadastrarCamiseta(String nome, double preco, String tamanho, int quantidadeEstoque);
    //CADASTRAR CALCA
    void CadastrarCalca(String nome, double preco, String tamanho, int quantidadeEstoque);
}
