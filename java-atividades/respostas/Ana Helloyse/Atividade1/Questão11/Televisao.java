package Atividade1.Questão11;

public class Televisao {

    String marca;
    int volume;
    int canal;

public Televisao(String marca, int volume, int canal) {
    this.marca = marca;
    this.volume = volume;
    this.canal = canal;
}

public void aumentarVolume() {

    if (volume < 100) {
        volume++;
        System.out.println("Volume aumentado para: " + volume);
    } else {
        System.out.println("Volume já está no máximo.");
    }
}

public void diminuirVolume() {

    if (volume > 0) {
        volume--;
        System.out.println("Volume diminuído para: " + volume);
    } else {
        System.out.println("Volume já está no mínimo.");
    }

}

public void mudarCanal(int novoCanal) {
        canal = novoCanal;
        System.out.println("Canal alterado para: " + canal);
}
     
public void exibirInformações() {
    System.out.println("Marca: " + marca);
    System.out.println("Volume: " + volume);
    System.out.println("Canal: " + canal);
}

}
    

