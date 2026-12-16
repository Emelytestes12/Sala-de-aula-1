package Lampada;

public class Main {
    public static void main(String[] args) {
        Lampada lampada1 = new Lampada();
        lampada1.cor = "Branca";
        lampada1.potencia = 9;
        lampada1.ligada = false;
        lampada1.ligar();
        lampada1.mostrarEstado();

        Lampada lampada2 = new Lampada();
        lampada2.cor = "Azul";
        lampada2.potencia = 12;
        lampada2.ligada = true;
        lampada2.desligar();
        lampada2.mostrarEstado();
    }
}
