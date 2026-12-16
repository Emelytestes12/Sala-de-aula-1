package atividade13_ArCondicionado;

public class ArCondicionado {
    private static final int TEMP_MINIMA = 16;
    private static final int TEMP_MAXIMA = 30;

    private String marca;
    private int temperatura;
    private boolean ligado;

    public ArCondicionado(String marca, int temperatura) {
        this.marca = marca;
        this.temperatura = Math.max(TEMP_MINIMA, Math.min(TEMP_MAXIMA, temperatura));
        this.ligado = false;
    }

    public void ligar() {
        if (ligado) {
            System.out.println("O ar-condicionado já está ligado.");
        } else {
            ligado = true;
            System.out.println("Ar-condicionado ligado.");
        }
    }

    public void desligar() {
        if (!ligado) {
            System.out.println("O ar-condicionado já está desligado.");
        } else {
            ligado = false;
            System.out.println("Ar-condicionado desligado.");
        }
    }

    public void aumentarTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho antes de alterar a temperatura.");
        } else if (temperatura >= TEMP_MAXIMA) {
            System.out.println("Temperatura máxima (" + TEMP_MAXIMA + " °C) atingida.");
        } else {
            temperatura++;
        }
    }

    public void diminuirTemperatura() {
        if (!ligado) {
            System.out.println("Ligue o aparelho antes de alterar a temperatura.");
        } else if (temperatura <= TEMP_MINIMA) {
            System.out.println("Temperatura mínima (" + TEMP_MINIMA + " °C) atingida.");
        } else {
            temperatura--;
        }
    }

    public void exibirEstado() {
        System.out.println(marca + " | " + (ligado ? "Ligado" : "Desligado") + " | " + temperatura + " °C");
    }

    public static void main(String[] args) {
        ArCondicionado ar = new ArCondicionado("LG", 24);
        ar.exibirEstado();

        ar.aumentarTemperatura(); // aparelho desligado
        ar.ligar();
        ar.aumentarTemperatura();
        ar.exibirEstado();

        // testando o limite máximo
        for (int i = 0; i < 10; i++) {
            ar.aumentarTemperatura();
        }
        ar.exibirEstado();

        // testando o limite mínimo
        for (int i = 0; i < 20; i++) {
            ar.diminuirTemperatura();
        }
        ar.exibirEstado();

        ar.desligar();
        ar.exibirEstado();
    }
}
