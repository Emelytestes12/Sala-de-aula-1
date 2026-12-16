package cadastroVeiculos;

public class carro {
    String modelo;
    String marca;
    int ano;
    boolean ligado;
    void exibirInformacoes(){
        System.out.println("modelo:" + modelo);
        System.out.println("marca:" + marca);
        System.out.println("ano:" + ano);
        System.out.println("status:" + ligado);
    }
    void ligar(){
            if (!ligado) {
                ligado = true;
                System.out.println("Modelo " + modelo + " foi ligado!");
            } else{ 
                System.out.println("modelo " + modelo + " já está ligado!");
            }
        }
    void desligar(){
            if (ligado){
                ligado = false;
                System.out.println("modelo " + modelo + " foi desligado!");
            } else{
                System.out.println("modelo " + modelo + " já está desligado!");
            }
        }
    }

