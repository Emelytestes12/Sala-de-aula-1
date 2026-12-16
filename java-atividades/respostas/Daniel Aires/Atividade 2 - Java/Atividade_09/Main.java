public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", 12);
        Computador pc = new Computador("Lenovo", "Linux Ubuntu");

        tv.ligar();
        tv.exibirEstado();
        tv.desligar();
        tv.exibirEstado();

        System.out.println("---");

        pc.ligar();
        pc.exibirEstado();
        pc.desligar();
        pc.exibirEstado();
    }
}