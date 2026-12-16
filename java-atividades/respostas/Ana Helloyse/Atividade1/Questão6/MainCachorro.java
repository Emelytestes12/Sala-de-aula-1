package Atividade1.Questão6;

public class MainCachorro {

    public static void main(String[] args) {

        Cachorro cachorro1 = new Cachorro("Juninho", "Labrador", 3);
        Cachorro cachorro2 = new Cachorro("Toby", "Poodle", 5);
        Cachorro cachorro3 = new Cachorro("Rex", "Pastor Alemão", 2);

        cachorro1.latir();
        cachorro1.brincar();
        cachorro1.exibirInformacoes();
       
        cachorro2.latir();
        cachorro2.brincar();
        cachorro2.exibirInformacoes();

        cachorro3.latir();
        cachorro3.brincar();
        cachorro3.exibirInformacoes();

    }
    
}
