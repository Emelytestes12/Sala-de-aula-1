package Calculadora;

class Calculadora {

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
        if (b == 0) {
            System.out.println("Invalidado. Nao e possivel dividir por zero.");
            return 0;
        }
        return a / b;
    }
}
