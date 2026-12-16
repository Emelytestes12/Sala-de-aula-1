package Atividade1.Questão7;

public class Aluno {

    String nome;
    double nota1;
    double nota2;
    boolean aprovado;

public Aluno(String nome, double nota1, double nota2) {
    this.nome = nome;
    this.nota1 = nota1;
    this.nota2 = nota2;
    this.aprovado = false;
}

public void calcularMedia() {
    double media = (nota1 + nota2) / 2;
    System.out.println("Média do aluno " + nome + ": " + media);

    aprovado = media >= 7.0;

    if (aprovado) {
        System.out.println(nome + " foi aprovado!");
    } else {
        System.out.println(nome + " foi reprovado!");
    }

    System.out.println("--------------------");

}

public void exibirResultado() {
    System.out.println("Nome do Aluno: " + nome);
    System.out.println("Nota 1: " + nota1);
    System.out.println("Nota 2: " + nota2);

}

}
