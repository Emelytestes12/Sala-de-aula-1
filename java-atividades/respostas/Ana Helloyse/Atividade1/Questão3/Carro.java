package Atividade1.Questão3;

public class Carro {

    String modelo;
    String marca;
    int ano;
    boolean ligado;

public void ligar() {

    if (!ligado) {
        ligado = true;
        System.out.println(modelo + " foi ligado.");
    } else {
        System.out.println(modelo + " já está ligado.");
    }
    
}
    
public void desligar() {

    if (ligado) {
        ligado = false;
        System.out.println(modelo + " foi desligado.");
    }

    System.out.println("=====================================");
}

public void exibirInformações() {
    System.out.println("Modelo: " + modelo);
    System.out.println("Marca: " + marca);
    System.out.println("Ano: " + ano);
    
    if (ligado) {
        System.out.println("Estado atual: ligado.");
    } else {
        System.out.println("Estado atual: desligado.");
    }

}


}
