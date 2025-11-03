public class Viagem {
    private String destino;
    private int dias;

    public Viagem(String destino, int dias) {
        this.destino = destino;
        this.dias = dias;
    }

    public void exibirResumo() {
        System.out.println("Viagem para: " + destino + " | Duração: " + dias + " dias");
    }
}
