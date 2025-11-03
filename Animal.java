public class Animal {
    private String nome;
    private String especie;

    public Animal(String nome, String especie) {
        this.nome = nome;
        this.especie = especie;
    }

    public void apresentar() {
        System.out.println(nome + " é um(a) " + especie);
    }
}
