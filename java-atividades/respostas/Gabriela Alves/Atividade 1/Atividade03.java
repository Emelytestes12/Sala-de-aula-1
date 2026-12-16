public class Atividade03 {

    static class Carro {
        String modelo;
        String marca;
        int ano;
        boolean ligado;

        void ligar() {
            if (ligado == false) {
                ligado = true;
                System.out.println(modelo + " foi ligado!");
            } else {
                System.out.println(modelo + " já está ligado!");
            }
        }

        void desligar() {
            if (ligado == true) {
                ligado = false;
                System.out.println(modelo + " foi desligado!");
            } else {
                System.out.println(modelo + " já está desligado!");
            }
        }

        void exibirInformacoes() {
            System.out.println("Modelo: " + modelo);
            System.out.println("Marca: " + marca);
            System.out.println("Ano: " + ano);
            System.out.println("Estado: " + (ligado ? "Ligado" : "Desligado"));
            System.out.println("----------------------");
        }
    }

    public static void main(String[] args) {

        Carro carro1 = new Carro();
        Carro carro2 = new Carro();

        carro1.modelo = "Civic";
        carro1.marca = "Honda";
        carro1.ano = 2022;
        carro1.ligado = false;

        carro2.modelo = "Onix";
        carro2.marca = "Chevrolet";
        carro2.ano = 2023;
        carro2.ligado = false;

        carro1.ligar();
        carro1.ligar();
        carro1.desligar();

        System.out.println();

        carro2.ligar();
        carro2.desligar();

        System.out.println("\nInformações dos carros:");

        carro1.exibirInformacoes();
        carro2.exibirInformacoes();
    }
}