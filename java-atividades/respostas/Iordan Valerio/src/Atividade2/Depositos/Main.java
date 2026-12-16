package Atividade2.Depositos;


public class Main {

    public static void main(String[] args) {

        Televisao tv = new Televisao("Samsung", 5);

        Computador pc = new Computador("Dell", "Windows 11");

        // Testando a televisão
        System.out.println("=== TELEVISÃO ===");

        tv.ligar();
        tv.exibirEstado();

        tv.desligar();
        tv.exibirEstado();

        System.out.println();

        // Testando o computador
        System.out.println("=== COMPUTADOR ===");

        pc.ligar();
        pc.exibirEstado();

        pc.desligar();
        pc.exibirEstado();
    }
}

