public class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public void aplicarDesconto(double porcentagem) {
        preco -= preco * (porcentagem / 100);
        System.out.println("Novo preço de " + nome + ": R$ " + preco);
    }
}
