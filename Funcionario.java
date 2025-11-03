public class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    void fazerPagamento(){
        System.out.println("Funcionario: " + nome + " recebera R$" + salario);
    }





}
