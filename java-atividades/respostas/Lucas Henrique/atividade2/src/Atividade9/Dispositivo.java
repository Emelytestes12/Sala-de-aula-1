package Atividade9;

public class Dispositivo {
    private String marca;
    private boolean ligado;

    public Dispositivo(String marca, boolean ligado) {
        this.marca = marca;
        this.ligado = ligado;
    }

    public String getMarca() {
        return this.marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public boolean isLigado() {
        return this.ligado;
    }

    public void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    public void ligar() {
        if (this.ligado) {
            System.out.println("O dispositivo ja esta ligado.");
        } else {
            this.ligado = true;
            System.out.println("O dispositivo foi ligado.");
        }
    }

    public void desligar() {
        if (!this.ligado) {
            System.out.println("O dispositivo ja esta desligado.");
        } else {
            this.ligado = false;
            System.out.println("O dispositivo foi desligado.");
        }
    }

    public void exibirEstado() {
        System.out.println("Marca: " + this.marca);
        System.out.println("Ligado: " + (this.ligado ? "Sim" : "Nao"));
    }
}
