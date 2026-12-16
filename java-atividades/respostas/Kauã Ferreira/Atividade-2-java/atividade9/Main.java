public class Main {
    public static void main(String[] args) {
        Televisao tv = new Televisao("Samsung", false, 5);
        Computador pc = new Computador("Dell", false, "Windows");
        tv.exibirEstado(); tv.ligar(); tv.exibirEstado(); tv.desligar(); tv.exibirEstado();
        pc.exibirEstado(); pc.ligar(); pc.exibirEstado(); pc.desligar(); pc.exibirEstado();
    }
}
