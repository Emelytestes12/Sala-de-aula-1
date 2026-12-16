package Atividade1.Questão5;

public class MainCelular {

    public static void main(String[] args) {

        Celular celular1 = new Celular("Samsung", "Galaxy S21", 65);
        Celular celular2 = new Celular("Apple", "iPhone 13", 75);

        celular1.exibirInformacoes();
        celular1.ligar();
        celular1.carregarBateria();

        celular2.exibirInformacoes();
        celular2.ligar();
        celular2.carregarBateria();

    }
    
    
}
