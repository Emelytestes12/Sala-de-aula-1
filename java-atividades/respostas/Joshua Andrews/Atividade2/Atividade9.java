public class Atividade9 {

    public static void main(String[] args) {

        Televisao televisao1 = new Televisao("Samsung", false, 5);

        Computador computador1 = new Computador("Dell", false, "Windows 11");

        televisao1.ligar();
        televisao1.exibirEstado();
        televisao1.desligar();
        televisao1.exibirEstado();

        System.out.println();

        computador1.ligar();
        computador1.exibirEstado();
        computador1.desligar();
        computador1.exibirEstado();

    }
}

class Dispositivo {

    private String marca;
    private boolean ligado;

    public Dispositivo(String marca, boolean ligado) {
        this.marca = marca;
        this.ligado = ligado;
    }

    public void ligar() {
        ligado = true;
        System.out.println("Dispositivo ligado!");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Dispositivo desligado!");
    }

    public void exibirEstado() {
        System.out.println("Marca: " + marca);

        if (ligado) {
            System.out.println("Estado: Ligado");
        } else {
            System.out.println("Estado: Desligado");
        }
    }

    public String getMarca() {
        return marca;
    }

    public boolean isLigado() {
        return ligado;
    }

    public void setLigado(boolean ligado) {
        this.ligado = ligado;
    }
}

class Televisao extends Dispositivo {

    private int canal;

    public Televisao(String marca, boolean ligado, int canal) {
        super(marca, ligado);
        this.canal = canal;
    }

    @Override
    public void ligar() {
        setLigado(true);
        System.out.println("Televisão ligada no canal informado");
    }

    @Override
    public void exibirEstado() {
        System.out.println("=== TELEVISÃO ===");
        super.exibirEstado();
        System.out.println("Canal: " + canal);
    }
}

class Computador extends Dispositivo {

    private String sistemaOperacional;

    public Computador(String marca, boolean ligado, String sistemaOperacional) {
        super(marca, ligado);
        this.sistemaOperacional = sistemaOperacional;
    }

    @Override
    public void ligar() {
        setLigado(true);
        System.out.println("Computador iniciando o sistema operacional");
    }

    @Override
    public void exibirEstado() {
        System.out.println("=== COMPUTADOR ===");
        super.exibirEstado();
        System.out.println("Sistema operacional: " + sistemaOperacional);
    }
}