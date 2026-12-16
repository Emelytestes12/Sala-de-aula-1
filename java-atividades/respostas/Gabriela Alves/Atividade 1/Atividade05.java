public class Atividade05 {

    static class Celular {
        String marca;
        String modelo;
        int bateria;

        void ligar() {
            if (bateria > 0) {
                System.out.println(modelo + " está ligado!");
            } else {
                System.out.println("Não é possível ligar. Bateria descarregada!");
            }
        }

        void exibirInformacoes() {
            System.out.println("Marca: " + marca);
            System.out.println("Modelo: " + modelo);
            System.out.println("Bateria: " + bateria + "%");
            System.out.println("----------------------");
        }

        void carregarBateria() {
            bateria = 100;
            System.out.println(modelo + " está com a bateria carregada!");
        }
    }

    public static void main(String[] args) {

        Celular celular1 = new Celular();
        Celular celular2 = new Celular();

        celular1.marca = "Samsung";
        celular1.modelo = "Galaxy S24";
        celular1.bateria = 30;

        celular2.marca = "Apple";
        celular2.modelo = "iPhone 15";
        celular2.bateria = 50;

        celular1.exibirInformacoes();
        celular2.exibirInformacoes();

        celular1.ligar();
        celular2.ligar();

        celular1.carregarBateria();
        celular2.carregarBateria();

        System.out.println("\nInformações atualizadas:");

        celular1.exibirInformacoes();
        celular2.exibirInformacoes();
    }
}