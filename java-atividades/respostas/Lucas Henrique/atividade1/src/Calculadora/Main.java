package Calculadora;

public class Main {
    public static void main(String[] args) {
        Calculadora calculadora1 = new Calculadora();

        System.out.println("Soma: " + calculadora1.somar(10, 5));
        System.out.println("Subtracao: " + calculadora1.subtrair(10, 5));
        System.out.println("Multiplicacao: " + calculadora1.multiplicar(10, 5));
        System.out.println("Divisao: " + calculadora1.dividir(10, 5));
        System.out.println("Divisao: " + calculadora1.dividir(10, 0));
    }
}
