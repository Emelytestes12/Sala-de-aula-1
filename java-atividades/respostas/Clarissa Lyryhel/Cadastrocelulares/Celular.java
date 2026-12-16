package Cadastrocelulares;

public class Celular {
    String marca;
    String modelo;
    int bateria;

    void exibirInformacoes(){
        System.out.println("Marca: " + marca);
        System.out.println("Modelo:" + modelo);
        System.out.println("Bateria: " + bateria);
    }
    
    void ligar(){
        if (bateria > 0){
            System.out.println("Celular carregado");
        } else{
            System.out.println("Celular descarregado");

        }    
    }
    void carregarBateria(){
       bateria = 100;
       System.out.println("Bateria carregada!"); 
    }

}
