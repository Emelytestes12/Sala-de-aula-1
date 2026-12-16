public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", false, 5);
        tv.exibirEstado();
        tv.ligar();
        tv.exibirEstado();
        tv.desligar();
        tv.exibirEstado();
        System.out.println();

        Computador pc = new Computador("Dell", false, "Windows");
        pc.exibirEstado();
        pc.ligar();
        pc.exibirEstado();
        pc.desligar();
        pc.exibirEstado();
        System.out.println();

    }
}
