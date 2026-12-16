package Televisao;

class Televisao {
    String marca;
    int volume;
    int canal;

    void aumentarVolume() {
        if (this.volume >= 100) {
            System.out.println("O volume ja esta no maximo (100).");
        } else {
            this.volume++;
            System.out.println("Volume aumentado para " + this.volume);
        }
    }

    void diminuirVolume() {
        if (this.volume <= 0) {
            System.out.println("O volume ja esta no minimo (0).");
        } else {
            this.volume--;
            System.out.println("Volume diminuido para " + this.volume);
        }
    }

    void mudarCanal(int novoCanal) {
        this.canal = novoCanal;
        System.out.println("Canal alterado para " + this.canal);
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + this.marca);
        System.out.println("Volume: " + this.volume);
        System.out.println("Canal: " + this.canal);
    }
}
