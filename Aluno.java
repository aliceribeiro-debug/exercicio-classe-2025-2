public class Aluno {
    private String nome;
    private double nota;

    public Aluno(String nome, double nota) {
        this.nome = nome;
        this.nota = nota;
    }

    public void verificarAprovacao() {
        if (nota >= 6) {
            System.out.println(nome + " foi aprovado(a)!");
        } else {
            System.out.println(nome + " foi reprovado(a).");
        }
    }
}
