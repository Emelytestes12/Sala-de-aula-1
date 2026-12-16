package Atividade9;

public class Computador extends Dispositivo {
    private String sistemaOperacional;

    public Computador(String marca, boolean ligado, String sistemaOperacional) {
        super(marca, ligado);
        this.sistemaOperacional = sistemaOperacional;
    }

    public String getSistemaOperacional() {
        return this.sistemaOperacional;
    }

    public void setSistemaOperacional(String sistemaOperacional) {
        this.sistemaOperacional = sistemaOperacional;
    }

    @Override
    public void ligar() {
        if (isLigado()) {
            System.out.println("O computador ja esta ligado.");
        } else {
            setLigado(true);
            System.out.println("Computador iniciando o sistema operacional " + this.sistemaOperacional);
        }
    }

    @Override
    public void exibirEstado() {
        super.exibirEstado();
        System.out.println("Sistema operacional: " + this.sistemaOperacional);
    }
}
