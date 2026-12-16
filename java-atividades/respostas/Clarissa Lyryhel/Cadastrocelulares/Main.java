package Cadastrocelulares;

public class Main {
    public static void main(String[] args) {
        Celular celular1 = new Celular();
        celular1.marca = "Samsung";
        celular1.modelo = "Galaxy S25";
        celular1.bateria = 0;
        celular1.exibirInformacoes();
        celular1.ligar();
        celular1.carregarBateria();

        Celular celular2 = new Celular();
        celular2.marca = "Redmi";
        celular2.modelo = "Note";
        celular2.bateria = 87;
        celular2.exibirInformacoes();
        celular2.ligar();
        celular2.carregarBateria();
    }
}
