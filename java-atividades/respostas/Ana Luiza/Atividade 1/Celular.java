public class Celular {
    String marca;
    String modelo;
    int bateria;

    void ligar() {
        if (bateria > 0) {
            System.out.println(modelo + " foi ligado");
        } else {
            System.out.println(modelo + " está sem bateria e não pode ser ligado");
        }
    }

    void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Bateria: " + bateria + "%");
    }

    void carregarBateria() {
        System.out.println("Carregando " + modelo + "...");
        while (bateria < 100) {
            bateria = bateria + 10;
            if (bateria > 100) {
                bateria = 100;
            }
            System.out.println("Bateria: " + bateria + "%");
        }
        System.out.println(modelo + " totalmente carregado.");
    }


    public static void main(String[] args) {
        Celular celular1 = new Celular();
        celular1.marca = "Samsung";
        celular1.modelo = "Galaxy S23 fe";
        celular1.bateria = 45;

        Celular celular2 = new Celular();
        celular2.marca = "Apple";
        celular2.modelo = "iPhone 11";
        celular2.bateria = 0;

        celular1.ligar();
        celular2.ligar(); 

        celular1.exibirInformacoes();
        celular2.exibirInformacoes();

        celular1.carregarBateria();
        celular2.carregarBateria();

        celular2.ligar(); 
    }
}
