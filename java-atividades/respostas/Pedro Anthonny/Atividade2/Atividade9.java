//Atividade 9 — Dispositivos Eletrônicos

class Dispositivo {
    private String marca;
    private boolean ligado;

    public Dispositivo(String marca) {
        this.marca = marca;
        this.ligado = false;
    }

    public void ligar() {
        ligado = true;
        System.out.println("Ligando dispositivo da marca " + marca + "...");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Dispositivo da marca " + marca + " desligado.");
    }

    public void exibirEstado() {
        System.out.println("Marca: " + marca);
        System.out.println("Estado: " + (ligado ? "Ligado" : "Desligado"));
    }
}

class Televisao extends Dispositivo {
    private int canal;

    public Televisao(String marca, int canal) {
        super(marca);
        this.canal = canal;
    }

    @Override
    public void ligar() {
        super.ligar();
        System.out.println("Televisão ligada no canal informado: " + canal);
    }

    @Override
    public void exibirEstado() {
        System.out.println("Tipo: Televisão");
        super.exibirEstado();
        System.out.println("Canal: " + canal);
    }
}

class Computador extends Dispositivo {
    private String sistemaOperacional;

    public Computador(String marca, String sistemaOperacional) {
        super(marca);
        this.sistemaOperacional = sistemaOperacional;
    }

    @Override
    public void ligar() {
        super.ligar();
        System.out.println("Computador iniciando o sistema operacional: " + sistemaOperacional);
    }

    @Override
    public void exibirEstado() {
        System.out.println("Tipo: Computador");
        super.exibirEstado();
        System.out.println("Sistema operacional: " + sistemaOperacional);
    }
}

public class Atividade9 {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", 5);
        Computador pc = new Computador("Dell", "Windows 11");

        tv.exibirEstado();
        tv.ligar();
        tv.exibirEstado();
        tv.desligar();
        System.out.println("-----------------------");

        pc.exibirEstado();
        pc.ligar();
        pc.exibirEstado();
        pc.desligar();
    }
}