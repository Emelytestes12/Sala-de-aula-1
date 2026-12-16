package Atividade09;
public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", 12);
        Computador pc = new Computador("Dell", "Linux Ubuntu");

        tv.ligar();
        tv.exibirEstado();
        tv.desligar();
        tv.exibirEstado();

        pc.ligar();
        pc.exibirEstado();
        pc.desligar();
        pc.exibirEstado();
    }
}
