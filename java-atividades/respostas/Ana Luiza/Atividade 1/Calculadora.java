public class Calculadora {
    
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
            System.out.println("Divisão por zero não é permitida");
            return 0;
        }
        return a / b;
    }

    public static void main(String[] args) {
        Calculadora calc = new Calculadora();

        System.out.println("Soma: " + calc.somar(20, 7));
        System.out.println("Subtração: " + calc.subtrair(20, 7));
        System.out.println("Multiplicação: " + calc.multiplicar(20, 7));
        System.out.println("Divisão: " + calc.dividir(20, 4));
        System.out.println("Divisão por zero:");
        System.out.println("Resultado: " + calc.dividir(20, 0));
    }
}
