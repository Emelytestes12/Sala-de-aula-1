package atividade10_Calculadora;

public class Calculadora {

    public double somar(double a, double b) {
        return a + b;
    }

    public double subtrair(double a, double b) {
        return a - b;
    }

    public double multiplicar(double a, double b) {
        return a * b;
    }

    // Retorna NaN quando o divisor é zero (a operação não é realizada)
    public double dividir(double a, double b) {
        if (b == 0) {
            System.out.println("Erro: divisão por zero não é permitida.");
            return Double.NaN;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        System.out.println("10 + 5 = " + calc.somar(10, 5));
        System.out.println("10 - 5 = " + calc.subtrair(10, 5));
        System.out.println("10 * 5 = " + calc.multiplicar(10, 5));

        double resultado = calc.dividir(10, 5);
        if (!Double.isNaN(resultado)) {
            System.out.println("10 / 5 = " + resultado);
        }

        resultado = calc.dividir(10, 0);
        if (!Double.isNaN(resultado)) {
            System.out.println("10 / 0 = " + resultado);
        }
    }
}
