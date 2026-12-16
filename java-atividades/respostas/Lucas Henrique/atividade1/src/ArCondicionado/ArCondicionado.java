package ArCondicionado;

class ArCondicionado {
    String marca;
    int temperatura;
    boolean ligado;

    void ligar() {
        if (this.ligado) {
            System.out.println("O ar-condicionado ja esta ligado.");
        } else {
            this.ligado = true;
            System.out.println("O ar-condicionado foi ligado.");
        }
    }

    void desligar() {
        if (!this.ligado) {
            System.out.println("O ar-condicionado ja esta desligado.");
        } else {
            this.ligado = false;
            System.out.println("O ar-condicionado foi desligado.");
        }
    }

    void aumentarTemperatura() {
        if (!this.ligado) {
            System.out.println("Ligue o ar-condicionado antes de mudar a temperatura.");
        } else if (this.temperatura >= 30) {
            System.out.println("A temperatura ja esta no maximo (30 C).");
        } else {
            this.temperatura++;
            System.out.println("Temperatura aumentada para " + this.temperatura + " C");
        }
    }

    void diminuirTemperatura() {
        if (!this.ligado) {
            System.out.println("Ligue o ar-condicionado antes de mudar a temperatura.");
        } else if (this.temperatura <= 16) {
            System.out.println("A temperatura ja esta no minimo (16 C).");
        } else {
            this.temperatura--;
            System.out.println("Temperatura diminuida para " + this.temperatura + " C");
        }
    }
}
