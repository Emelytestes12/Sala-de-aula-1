public class Atividade08 {

    static class Lampada {
        String cor;
        int potencia;
        boolean ligada;

        void ligar() {
            ligada = true;
            System.out.println("Lâmpada ligada!");
        }

        void desligar() {
            ligada = false;
            System.out.println("Lâmpada desligada!");
        }

        void mostrarEstado() {
            System.out.println("Cor: " + cor);
            System.out.println("Potência: " + potencia + "W");

            if (ligada == true) {
                System.out.println("Estado: Ligada");
            } else {
                System.out.println("Estado: Desligada");
            }

            System.out.println("----------------------");
        }
    }

    public static void main(String[] args) {

        Lampada lampada1 = new Lampada();
        Lampada lampada2 = new Lampada();

        lampada1.cor = "Branca";
        lampada1.potencia = 15;
        lampada1.ligada = true;

        lampada2.cor = "Amarela";
        lampada2.potencia = 20;
        lampada2.ligada = false;

        lampada1.mostrarEstado();
        lampada2.mostrarEstado();

        lampada2.ligar();

        System.out.println("\nEstados atualizados:");

        lampada1.mostrarEstado();
        lampada2.mostrarEstado();
    }
}