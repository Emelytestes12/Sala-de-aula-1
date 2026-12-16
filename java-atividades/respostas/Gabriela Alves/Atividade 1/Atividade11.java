public class Atividade11 {

    static class Televisao {
        String marca;
        int volume;
        int canal;

        void aumentarVolume() {
            if (volume < 100) {
                volume++;
                System.out.println("Volume aumentado!");
            } else {
                System.out.println("Volume máximo atingido!");
            }
        }

        void diminuirVolume() {
            if (volume > 0) {
                volume--;
                System.out.println("Volume diminuído!");
            } else {
                System.out.println("Volume mínimo atingido!");
            }
        }

        void mudarCanal(int novoCanal) {
            if (novoCanal > 0) {
                canal = novoCanal;
                System.out.println("Canal alterado!");
            } else {
                System.out.println("Canal inválido!");
            }
        }

        void exibirInformacoes() {
            System.out.println("Marca: " + marca);
            System.out.println("Volume: " + volume);
            System.out.println("Canal: " + canal);
        }
    }

    public static void main(String[] args) {

        Televisao tv = new Televisao();

        tv.marca = "Samsung";
        tv.volume = 50;
        tv.canal = 10;

        System.out.println("Informações iniciais:");
        tv.exibirInformacoes();

        System.out.println("\nAlterando volume e canal:");

        tv.aumentarVolume();
        tv.aumentarVolume();
        tv.diminuirVolume();

        tv.mudarCanal(25);

        System.out.println("\nInformações atualizadas:");
        tv.exibirInformacoes();
    }
}