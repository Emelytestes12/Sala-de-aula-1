package atividade05_Celular;

public class Celular {
    private String marca;
    private String modelo;
    private int bateria; // 0 a 100
    private boolean ligado;

    public Celular(String marca, String modelo, int bateria) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
        this.ligado = false;
    }

    public void ligar() {
        if (ligado) {
            System.out.println(modelo + " já está ligado.");
        } else if (bateria == 0) {
            System.out.println(modelo + " está sem bateria e não pode ser ligado.");
        } else {
            ligado = true;
            System.out.println(modelo + " ligado.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca + " | Modelo: " + modelo
                + " | Bateria: " + bateria + "% | Ligado: " + (ligado ? "sim" : "não"));
    }

    public void carregarBateria() {
        System.out.println("Carregando " + modelo + "...");
        while (bateria < 100) {
            bateria = Math.min(100, bateria + 20);
            System.out.println("  Bateria: " + bateria + "%");
        }
        System.out.println(modelo + " totalmente carregado.");
    }

    public static void main(String[] args) {
        Celular c1 = new Celular("Samsung", "Galaxy S23", 35);
        Celular c2 = new Celular("Apple", "iPhone 14", 0);

        c1.exibirInformacoes();
        c2.exibirInformacoes();

        c1.ligar();
        c2.ligar();

        System.out.println();
        c1.carregarBateria();
        c2.carregarBateria();

        System.out.println();
        c2.ligar();
        c1.exibirInformacoes();
        c2.exibirInformacoes();
    }
}
