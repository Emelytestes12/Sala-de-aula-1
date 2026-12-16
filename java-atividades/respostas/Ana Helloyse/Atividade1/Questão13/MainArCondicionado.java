package Atividade1.Questão13;

public class MainArCondicionado {

    public static void main(String [] args) {

        ArCondicionado arCondicionado1 = new ArCondicionado ("LG", 22.0);

        System.out.println("ESTADO INICIAL");
        arCondicionado1.mostrarInformacoes();

        arCondicionado1.ligar();

        arCondicionado1.aumentarTemperatura();
        arCondicionado1.aumentarTemperatura();

        arCondicionado1.diminuirTemperatura();

        System.out.println("\nESTADO ATUALIZADO");
        arCondicionado1.mostrarInformacoes();

        arCondicionado1.desligar();

        arCondicionado1.mostrarInformacoes();
    }
    
}
