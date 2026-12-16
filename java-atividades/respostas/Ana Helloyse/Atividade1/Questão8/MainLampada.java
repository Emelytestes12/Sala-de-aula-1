package Atividade1.Questão8;

public class MainLampada {

    public static void main(String[] args) {

        Lampada lampada1 = new Lampada("Branca", 60, true);
        Lampada lampada2 = new Lampada("Amarela", 100, false); 

        System.out.println("----- LÂMPADA 1 -----");
        lampada1.mostrarEstado();

        System.out.println("\nDesligando a lâmpada 1...");
        lampada1.desligar();
        lampada1.mostrarEstado();
        System.out.println("--------------------");

        System.out.println("----- LÂMPADA 2 -----");
        lampada2.mostrarEstado();

        System.out.println("\nLigando a lâmpada 2...");
        lampada2.ligar();
        lampada2.mostrarEstado();
        System.out.println("--------------------");
}

}
    

