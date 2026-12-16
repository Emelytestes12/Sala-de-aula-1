package Atividade1.Questão10;

public class MainCalculadora {

    public static void main(String[] args) {

        Calculadora calculadora = new Calculadora();

        double soma = calculadora.somar(5, 3);
        double subtracao = calculadora.subtrair(10, 4); 
        double multiplicacao = calculadora.multiplicar(2, 6);

        System.out.println("Soma: " + soma);
        System.out.println("Subtração: " + subtracao);
        System.out.println("Multiplicação: " + multiplicacao);

        double divisor = 5;

        if (divisor != 0) {
            double divisao = calculadora.dividir(10, divisor);
            System.out.println("Divisão: " + divisao);
        } else {
            System.out.println("Erro: não é possível dividir por zero!");
        }
    }
    
}
