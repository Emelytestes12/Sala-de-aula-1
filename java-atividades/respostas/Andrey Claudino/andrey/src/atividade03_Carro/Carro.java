package atividade03_Carro;

public class Carro {
    private String modelo;
    private String marca;
    private int ano;
    private boolean ligado;

    public Carro(String modelo, String marca, int ano) {
        this.modelo = modelo;
        this.marca = marca;
        this.ano = ano;
        this.ligado = false;
    }

    public void ligar() {
        if (ligado) {
            System.out.println(modelo + " já está ligado.");
        } else {
            ligado = true;
            System.out.println(modelo + " ligado.");
        }
    }

    public void desligar() {
        if (!ligado) {
            System.out.println(modelo + " já está desligado.");
        } else {
            ligado = false;
            System.out.println(modelo + " desligado.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("Modelo: " + modelo + " | Marca: " + marca + " | Ano: " + ano
                + " | Ligado: " + (ligado ? "sim" : "não"));
    }

    public static void main(String[] args) {
        Carro carro1 = new Carro("Onix", "Chevrolet", 2022);
        Carro carro2 = new Carro("Corolla", "Toyota", 2023);

        carro1.exibirInformacoes();
        carro1.ligar();
        carro1.ligar(); // desafio: não liga duas vezes seguidas
        carro1.exibirInformacoes();
        carro1.desligar();

        System.out.println();
        carro2.exibirInformacoes();
        carro2.ligar();
        carro2.exibirInformacoes();
        carro2.desligar();
        carro2.desligar();
    }
}
