package atividade09_dispositivos;

public class Dispositivo {
    private String marca;
    private boolean ligado;

    public Dispositivo(String marca, boolean ligado) {
        this.marca = marca;
        this.ligado = ligado;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public boolean isLigado() {
        return ligado;
    }

    public void ligar() {
        ligado = true;
        System.out.println(marca + " ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println(marca + " desligado.");
    }

    public void exibirEstado() {
        System.out.println("Marca: " + marca + " | Estado: " + (ligado ? "ligado" : "desligado"));
    }
}
