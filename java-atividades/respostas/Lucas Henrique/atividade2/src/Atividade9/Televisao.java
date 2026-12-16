package Atividade9;

public class Televisao extends Dispositivo {
    private int canal;

    public Televisao(String marca, boolean ligado, int canal) {
        super(marca, ligado);
        this.canal = canal;
    }

    public int getCanal() {
        return this.canal;
    }

    public void setCanal(int canal) {
        this.canal = canal;
    }

    @Override
    public void ligar() {
        if (isLigado()) {
            System.out.println("A televisao ja esta ligada.");
        } else {
            setLigado(true);
            System.out.println("Televisao ligada no canal " + this.canal);
        }
    }

    @Override
    public void exibirEstado() {
        super.exibirEstado();
        System.out.println("Canal: " + this.canal);
    }
}
