public class Atividade10 {

    static class Calculadora {

        double somar(double a, double b) {
            return a + b;
        }

        double subtrair(double a, double b) {
            return a - b;
        }

        double multiplicar(double a, double b) {
            return a * b;
        }

        double dividir(double a, double b) {
            if (b != 0) {
                return a / b;
            } else {
                System.out.println("Erro: não é possível dividir por zero!");
                return 0;
            }
        }
    }

    public static void main(String[] args) {

        Calculadora calculadora = new Calculadora();

        double numero1 = 20;
        double numero2 = 5;

        System.out.println("Soma: " + calculadora.somar(numero1, numero2));

        System.out.println("Subtração: " + calculadora.subtrair(numero1, numero2));

        System.out.println("Multiplicação: " + calculadora.multiplicar(numero1, numero2));

        System.out.println("Divisão: " + calculadora.dividir(numero1, numero2));

        System.out.println("\nTestando divisão por zero:");

        calculadora.dividir(numero1, 0);
    }
}