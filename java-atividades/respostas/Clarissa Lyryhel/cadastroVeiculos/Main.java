package cadastroVeiculos;

public class Main {
    public static void main(String[] args) {
      carro carro1 = new carro();
      carro1.modelo = "Passat";
      carro1.marca = "Volkswagen";
      carro1.ano =  2021;
      carro1.ligado = true;
      carro1.exibirInformacoes();
      carro1.ligar();
      carro1.ligar();
      carro1.desligar();

      carro carro2 = new carro();
      carro2.modelo = "BR-800";
      carro2.marca = "Gurgel";
      carro2.ano = 1992;
      carro2.ligado = false;
      carro2.exibirInformacoes();
      carro2.ligar();
      carro2.ligar();
      carro2.desligar();
    }
}
