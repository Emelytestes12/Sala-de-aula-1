public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", 12);
        Computador pc = new Computador("Dell", "Windows 11");

        System.out.println("=== Televisão ===");
        tv.ligar();
        tv.exibirEstado();
        tv.desligar();
        tv.exibirEstado();

        System.out.println("=== Computador ===");
        pc.ligar();
        pc.exibirEstado();
        pc.desligar();
        pc.exibirEstado();
    }
}
