public class Carro {
    String modelo;
    String marca;
    int ano;
    boolean ligado = false;

    void ligar() {
        if (ligado == false) {
            ligado = true;
        System.out.println("O carro está ligado!");
        } else {
            System.out.println("Ocarro já está ligado!");
        }
        }
    
        void desligar() {
            ligado = false ;
            System.out.println("O carro está desligado!");
        }

    void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Marca: " + marca);
        System.out.println("Ano: " + ano);
        System.out.println("Ligado:" + ligado);
    }
}
