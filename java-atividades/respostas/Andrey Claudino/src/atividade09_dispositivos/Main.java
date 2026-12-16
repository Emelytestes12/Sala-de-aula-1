package atividade09_dispositivos;

public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", false, 8);
        Computador computador = new Computador("Dell", false, "Windows 11");

        System.out.println("=== Televisão ===");
        tv.exibirEstado();
        tv.ligar();
        tv.exibirEstado();
        tv.desligar();
        tv.exibirEstado();

        System.out.println();
        System.out.println("=== Computador ===");
        computador.exibirEstado();
        computador.ligar();
        computador.exibirEstado();
        computador.desligar();
        computador.exibirEstado();
    }
}
