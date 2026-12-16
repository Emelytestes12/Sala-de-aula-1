package Lampada;

class Lampada {
    String cor;
    int potencia;
    boolean ligada;

    void ligar() {
        if (this.ligada) {
            System.out.println("A lampada ja esta ligada.");
        } else {
            this.ligada = true;
            System.out.println("A lampada foi ligada.");
        }
    }

    void desligar() {
        if (!this.ligada) {
            System.out.println("A lampada ja esta desligada.");
        } else {
            this.ligada = false;
            System.out.println("A lampada foi desligada.");
        }
    }

    void mostrarEstado() {
        System.out.println("Cor: " + this.cor);
        System.out.println("Potencia: " + this.potencia + "W");
        System.out.println("Ligada: " + (this.ligada ? "Sim" : "Nao"));
    }
}
