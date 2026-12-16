package Atividade1.Questão8;

public class Lampada {

    String cor;
    double potencia;
    boolean ligada;

public Lampada(String cor, double potencia, boolean ligada) {
    this.cor = cor;
    this.potencia = potencia;
    this.ligada = ligada;
}

public void ligar() {
    ligada = true;
    System.out.println("A lâmpada está ligada.");
}

public void desligar() {
    ligada = false;
    System.out.println("A lâmpada está desligada.");

}

 public void mostrarEstado() {

    System.out.println("Cor: " + cor);
    System.out.println("Potência: " + potencia + "W");

    if (ligada) {
        System.out.println("Estado: Ligada");
    } else {
        System.out.println("Estado: Desligada");
    }

}

}
