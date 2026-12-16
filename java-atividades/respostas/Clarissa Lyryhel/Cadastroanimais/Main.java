package Cadastroanimais;

public class Main {
    public static void main(String[] args) {
        
    Cachorro cachorro1 = new Cachorro();
    cachorro1.nome = "Tobi";
    cachorro1.raca = "Pincher";
    cachorro1.idade = 6;
    cachorro1.exibirDados();
    cachorro1.latir();
    cachorro1.brincar();

    Cachorro cachorro2 = new Cachorro();
    cachorro2.nome = "Mel";
    cachorro2.raca = "Salsicha";
    cachorro2.idade = 11;
    cachorro2.exibirDados();
    cachorro2.latir();
    cachorro2.brincar();

    Cachorro cachorro3 = new Cachorro();
    cachorro3.nome = "Malu";
    cachorro3.raca = "Salsicha";
    cachorro3.idade = 3;
    cachorro3.exibirDados();
    cachorro3.latir();
    cachorro3.brincar();
    }

}


