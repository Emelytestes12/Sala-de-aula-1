public class Celular {
    private String marca;
    private String modelo;
    private int bateria;

    public Celular(String marca, String modelo, int bateria) {
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = Math.max(0, Math.min(100, bateria));
    }

    public void ligar() {
        if (bateria > 0) {
            System.out.println(modelo + " ligado.");
        } else {
            System.out.println("Nao e possivel ligar: bateria descarregada.");
        }
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Bateria: " + bateria + "%");
    }

    public void carregarBateria() {
        bateria = 100;
        System.out.println(modelo + " carregado.");
    }
}
