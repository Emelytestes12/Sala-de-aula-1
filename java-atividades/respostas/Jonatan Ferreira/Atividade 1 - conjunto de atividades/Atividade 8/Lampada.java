public class Lampada {
    String cor;
    int potencia;
    boolean ligada = false;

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

        System.out.println("--------------------");
    }
}