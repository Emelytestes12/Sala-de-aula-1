package Atividade1.Questão3;

public class MainCarro {

    public static void main(String[] args) {

        Carro carro1 = new Carro();
        carro1.modelo = "Civic";
        carro1.marca = "Honda";
        carro1.ano = 2020;
        carro1.ligado = false;

        Carro carro2 = new Carro();
        carro2.modelo = "Corolla";
        carro2.marca = "Toyota";
        carro2.ano = 2021;
        carro2.ligado = false;


        carro1.ligar();
        carro1.ligar();
        carro1.exibirInformações();
        carro1.desligar();

        carro2.ligar();
        carro2.ligar();
        carro2.exibirInformações();
        carro2.desligar();

    }
    
}
