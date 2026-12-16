package Carro;

public class Main {
    public static void main(String[] args) {
        Carro carro1 = new Carro();
        carro1.marca = "Toyota";
        carro1.modelo = "Corolla";
        carro1.ano = 2023;
        carro1.ligado = true;
        carro1.ligar();
        carro1.desligar();
    }
}
