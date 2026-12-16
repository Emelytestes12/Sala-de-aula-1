public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", 12);
        Computador computador = new Computador("Dell", "Windows 11");

        System.out.println("=== TELEVISÃO ===");
        tv.ligar();
        tv.exibirEstado();
        tv.desligar();

        System.out.println("\n=== COMPUTADOR ===");
        computador.ligar();
        computador.exibirEstado();
        computador.desligar();
    }
}
