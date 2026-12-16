package Atividade1.Questão11;

public class MainTelevisao {

    public static void main(String [] args) {

        Televisao televisao1 = new Televisao("Samsung", 67, 8);

        System.out.println("------ INFORMAÇÕES INICIAIS DA TELEVISÃO ------");
        televisao1.exibirInformações();

        televisao1.aumentarVolume();
        televisao1.aumentarVolume();
        televisao1.aumentarVolume();

        televisao1.diminuirVolume();

        televisao1.mudarCanal(15);

        System.out.println("\n------ INFORMAÇÕES FINAIS DA TELEVISÃO ------");
        televisao1.exibirInformações();
    }
    
}
