public class Televisao {

    String marca;
    int volume;
    int canal;

    void aumentarVolume() {
        if (volume < 100) {
            volume = volume + 5;
            if (volume > 100) {
                volume = 100;
            }
            System.out.println("Volume aumentado para " + volume);
        } else {
            System.out.println("Volume já está no máximo");
        }
    }

    void diminuirVolume() {
        if (volume > 0) {
            volume = volume - 5;
            if (volume < 0) {
                volume = 0;
            }
            System.out.println("Volume diminuído para " + volume);
        } else {
            System.out.println("Volume já está no mínimo");
        }
    }

    void mudarCanal(int novoCanal) {
        if (novoCanal > 0) {
            canal = novoCanal;
            System.out.println("Canal alterado para " + canal + ".");
        } else {
            System.out.println("Canal inválido.");
        }
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Volume: " + volume);
        System.out.println("Canal: " + canal);
    }

    public static void main(String[] args) {
        Televisao tv = new Televisao();
        tv.marca = "LG";
        tv.volume = 55;
        tv.canal = 13;

        tv.exibirInformacoes();

        tv.aumentarVolume();
        tv.aumentarVolume();
        tv.diminuirVolume();
        tv.mudarCanal(5);
        tv.exibirInformacoes();

        tv.volume = 97;
        tv.aumentarVolume();
        tv.aumentarVolume();

        tv.volume = 1;
        tv.diminuirVolume();
        tv.diminuirVolume();
    }
}