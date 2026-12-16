public class Dispositivo {
    private String marca;
    private boolean ligado;

    public Dispositivo(String marca) {
        this.marca = marca;
        this.ligado = false;
    }

    public String getMarca() { return marca; }
    public void setMarca(String marca) { this.marca = marca; }

    public boolean isLigado() { return ligado; }
    protected void setLigado(boolean ligado) { this.ligado = ligado; }

    public void ligar() {
        this.ligado = true;
        System.out.println("Dispositivo ligado.");
    }

    public void desligar() {
        this.ligado = false;
        System.out.println(marca + " desligado.");
    }

    public void exibirEstado() {
        String estado = ligado ? "Ligado" : "Desligado";
        System.out.println("Dispositivo (" + marca + ") - Estado: " + estado);
    }
}