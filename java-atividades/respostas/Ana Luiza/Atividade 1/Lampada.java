public class Lampada {

    String cor;
    int potencia;
    boolean ligado;
    
void ligar() {
        if (ligado) {
            System.out.println("A lâmpada " + cor + " já está ligada.");
        } else {
            ligado = true;
            System.out.println("A lâmpada " + cor + " foi ligada.");
        }
    }

    void desligar() {
        if (!ligado) {
            System.out.println("A lâmpada " + cor + " já está desligada.");
        } else {
            ligado = false;
            System.out.println("A lâmpada " + cor + " foi desligada.");
        }
    }

    void mostrarEstado() {
        System.out.println("Cor: " + cor);
        System.out.println("Potência: " + potencia + "W");
        System.out.println("Estado: " + (ligado ? "Ligada" : "Desligada"));
    }

    public static void main(String[] args) {
        Lampada lampada1 = new Lampada();
        lampada1.cor = "Branca";
        lampada1.potencia = 50;
        lampada1.ligado = true;   

        Lampada lampada2 = new Lampada();
        lampada2.cor = "Amarela";
        lampada2.potencia = 40;
        lampada2.ligado = false;  

        lampada1.mostrarEstado();
        lampada2.mostrarEstado();

        lampada1.desligar();
        lampada2.ligar();

        lampada1.mostrarEstado();
        lampada2.mostrarEstado();
    }
}