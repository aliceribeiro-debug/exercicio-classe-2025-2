public class Carro {
    private String modelo;
    private int ano;
    
    public Carro(String modelo, int ano) {
        this.modelo = modelo;
        this.ano = ano;
    }

    public void mostrarCarro() {
        System.out.println("O modelo do carro é: " + modelo + ", e seu ano de fabricação é: " + ano);
    }
}
