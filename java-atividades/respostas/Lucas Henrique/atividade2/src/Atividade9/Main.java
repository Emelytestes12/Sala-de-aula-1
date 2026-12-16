package Atividade9;

public class Main {
    public static void main(String[] args) {
        Televisao tv1 = new Televisao("Samsung", false, 7);
        tv1.exibirEstado();
        tv1.ligar();
        tv1.ligar();
        tv1.exibirEstado();
        tv1.desligar();
        tv1.exibirEstado();

        System.out.println();

        Computador computador1 = new Computador("Dell", false, "Windows 11");
        computador1.exibirEstado();
        computador1.ligar();
        computador1.exibirEstado();
        computador1.desligar();
        computador1.desligar();
        computador1.exibirEstado();
    }
}
