
public class Funcionario extends Pessoa {

// ATRIBUTOS
    private String cargo;
    private double salario;

// CONSTRUTOR
    public Funcionario(String nome, String cpf, Endereco endereco, String cargo, double salario) {
        super(nome, cpf, endereco);
        this.cargo = cargo;
        this.salario = salario;
    }
//GETTER E SETTER

    public String getCargo() {
        return cargo;
    }

    public void setCargo(String cargo) {
        this.cargo = cargo;
    }

    public double getSalario() {
        return salario;
    }

    public void setSalario(double salario) {
        this.salario = salario;
    }
//EXIBIR DETALHES

    public String exibirDetalhes() {
        return super.exibirDetalhes() + ", Cargo: " + cargo + ", Salario: " + salario;
    }
}