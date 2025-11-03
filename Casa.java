public class Casa {
    private String endereco;
    private int quartos;

    public Casa(String endereco, int quartos) {
        this.endereco = endereco;
        this.quartos = quartos;
    }

    public void exibirDetalhes() {
        System.out.println("Casa localizada em " + endereco + " com " + quartos + " quartos.");
    }
}
