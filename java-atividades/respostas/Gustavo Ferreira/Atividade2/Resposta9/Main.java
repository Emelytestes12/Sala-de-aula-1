package Resposta9;

// Main.java
public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", 12);
        Computador pc = new Computador("Dell", "Ubuntu Linux");

        System.out.println("=== Televisão ===");
        tv.exibirEstado();
        tv.ligar();
        tv.exibirEstado();
        tv.desligar();
        tv.exibirEstado();

        System.out.println("\n=== Computador ===");
        pc.exibirEstado();
        pc.ligar();
        pc.exibirEstado();
        pc.desligar();
        pc.exibirEstado();
    }
}