package Carro;

class Carro {
    String marca;
    String modelo;
    int ano;
    boolean ligado;

    void ligar() {
        if (this.ligado) {
            System.out.println("O carro ja esta ligado. Desligue antes para ligar-lo novamente.");
        } else {
            this.ligado = true;
            System.out.println("O carro foi ligado.");
        }
    }

    void desligar() {
        if (!this.ligado) {
            System.out.println("O carro ja esta desligado. Ligue antes para desligar-lo novamente.");
        } else {
            this.ligado = false;
            System.out.println("O carro foi desligado.");
        }
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + this.marca);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Ano: " + this.ano);
        System.out.println("Ligado: " + (this.ligado ? "Sim" : "Nao"));
    }
}
