package Celular;

class Celular {
    String marca;
    String modelo;
    int bateria;

    void ligar() {
        if (this.bateria > 0) {
            System.out.println("O celular " + this.modelo + " foi ligado.");
        } else {
            System.out.println("O celular " + this.modelo + " esta sem bateria. Carregue antes de ligar.");
        }
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + this.marca);
        System.out.println("Modelo: " + this.modelo);
        System.out.println("Bateria: " + this.bateria + "%");
    }

    void carregarBateria() {
        if (this.bateria == 100) {
            System.out.println("A bateria ja esta totalmente carregada.");
        } else {
            this.bateria = 100;
            System.out.println("Carregando... A bateria do " + this.modelo + " esta em 100%.");
        }
    }
}
