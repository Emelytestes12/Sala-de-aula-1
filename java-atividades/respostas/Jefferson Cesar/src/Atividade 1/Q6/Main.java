public class Main {
    public static void main(String[] args) {
        Cachorro cachorro1 = new Cachorro("Rex", "Labrador", 3);
        Cachorro cachorro2 = new Cachorro("Mel", "Poodle", 2);
        Cachorro cachorro3 = new Cachorro("Thor", "Pastor Alemao", 5);

        cachorro1.exibirDados();
        cachorro1.latir();
        cachorro1.brincar();

        cachorro2.exibirDados();
        cachorro2.latir();
        cachorro2.brincar();

        cachorro3.exibirDados();
        cachorro3.latir();
        cachorro3.brincar();
    }
}
