public class Televisao {
    private String marca;
    private int volume;
    private int canal;

    public Televisao(String marca, int volume, int canal) {
        this.marca = marca;
        this.volume = Math.max(0, Math.min(100, volume));
        this.canal = canal;
    }

    public void aumentarVolume() {
        if (volume < 100) {
            volume++;
        } else {
            System.out.println("Volume ja esta no maximo.");
        }
    }

    public void diminuirVolume() {
        if (volume > 0) {
            volume--;
        } else {
            System.out.println("Volume ja esta no minimo.");
        }
    }

    public void mudarCanal(int novoCanal) {
        if (novoCanal > 0) {
            canal = novoCanal;
        } else {
            System.out.println("Canal invalido.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Volume: " + volume);
        System.out.println("Canal: " + canal);
    }
}
