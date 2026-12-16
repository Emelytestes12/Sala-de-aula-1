public class ArCondicionado {
    private String marca;
    private int temperatura;
    private boolean ligado;

    public ArCondicionado(String marca, int temperatura) {
        this.marca = marca;
        this.temperatura = Math.max(16, Math.min(30, temperatura));
        this.ligado = false;
    }

    public void ligar() {
        ligado = true;
        System.out.println("Ar-condicionado ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Ar-condicionado desligado.");
    }

    public void aumentarTemperatura() {
        if (temperatura < 30) {
            temperatura++;
        } else {
            System.out.println("Temperatura maxima: 30 C.");
        }
    }

    public void diminuirTemperatura() {
        if (temperatura > 16) {
            temperatura--;
        } else {
            System.out.println("Temperatura minima: 16 C.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Temperatura: " + temperatura + " C");
        System.out.println("Estado: " + (ligado ? "Ligado" : "Desligado"));
    }
}
