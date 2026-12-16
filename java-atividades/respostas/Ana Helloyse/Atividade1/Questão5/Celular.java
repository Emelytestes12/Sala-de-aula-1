package Atividade1.Questão5;

public class Celular {

    String marca;
    String modelo;
    int bateria;

public Celular(String marca, String modelo, int bateria) {
    this.marca = marca;
    this.modelo = modelo;
    this.bateria = bateria;
}
    
public void ligar() {
    System.out.println("O celular " + marca + " " + modelo + " está ligado.");
}

public void exibirInformacoes() {
    System.out.println("Marca: " + marca);
    System.out.println("Modelo: " + modelo);
    System.out.println("Bateria: " + bateria + "%");

}

public void carregarBateria() {

    System.out.println("Carregando o " + modelo + "...");

    while (bateria < 100) {

        bateria += 10;

        if (bateria > 100) {
            bateria = 100;
        }

        System.out.println("Bateria: " + bateria + "%");
    }

    System.out.println("Celular totalmente carregado!");
    System.out.println("--------------------");
}

}
