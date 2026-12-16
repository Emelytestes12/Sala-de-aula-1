package atividade11_Televisao;

public class Televisao {
    private String marca;
    private int volume;
    private int canal;

    public Televisao(String marca, int volume, int canal) {
        this.marca = marca;
        this.volume = Math.max(0, Math.min(100, volume));
        this.canal = canal;
    }

    public void aumentarVolume() {
        if (volume < 100) {
            volume++;
        } else {
            System.out.println("Volume já está no máximo (100).");
        }
    }

    public void diminuirVolume() {
        if (volume > 0) {
            volume--;
        } else {
            System.out.println("Volume já está no mínimo (0).");
        }
    }

    public void mudarCanal(int novoCanal) {
        if (novoCanal < 1) {
            System.out.println("Canal inválido.");
        } else {
            canal = novoCanal;
        }
    }

    public void exibirInformacoes() {
        System.out.println("TV " + marca + " | Volume: " + volume + " | Canal: " + canal);
    }

    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", 50, 5);
        tv.exibirInformacoes();

        for (int i = 0; i < 3; i++) {
            tv.aumentarVolume();
        }
        tv.mudarCanal(12);
        tv.exibirInformacoes();

        // testando o limite superior
        for (int i = 0; i < 60; i++) {
            tv.aumentarVolume();
        }
        tv.exibirInformacoes();

        // testando o limite inferior
        for (int i = 0; i < 105; i++) {
            tv.diminuirVolume();
        }
        tv.mudarCanal(0);
        tv.exibirInformacoes();
    }
}
