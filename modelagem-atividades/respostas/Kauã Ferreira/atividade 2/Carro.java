public class Carro {

    private String modelo;
    private int ano;

    public Carro(String modelo, int ano) {
        this.modelo = modelo;
        this.ano = ano;
    }

    public String getModelo() {
        return modelo;
    }

    public void ligar() {
        System.out.println("O carro está ligado!");
    }
}