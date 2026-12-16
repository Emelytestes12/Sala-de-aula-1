package Lampadainteligente;

public class Lampada {
    String cor;
    int potencia;
    boolean ligada;

    void ligar(){
        ligada = true;
    }
    void desligar(){
        ligada = false;
    }
    void mostrarEstado(){
        System.out.println("Cor: " + cor);
        System.out.println("Potencia: " + potencia);

        if(ligada){
            System.out.println("A lampada está ligada");
        } else {
            System.out.println("A lampada está desligada!");
        }
    }

}
