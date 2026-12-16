public class Main {
    public static void main(String[] args) {
        Lampada lampada1 = new Lampada("Branca", 12, true);
        Lampada lampada2 = new Lampada("Amarela", 9, false);

        lampada1.mostrarEstado();
        lampada2.mostrarEstado();

        lampada2.ligar();
        lampada1.desligar();

        lampada1.mostrarEstado();
        lampada2.mostrarEstado();
    }
}
