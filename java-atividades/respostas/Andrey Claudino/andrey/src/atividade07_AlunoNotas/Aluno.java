package atividade07_AlunoNotas;

public class Aluno {
    private String nome;
    private double nota1;
    private double nota2;

    public Aluno(String nome, double nota1, double nota2) {
        this.nome = nome;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public double calcularMedia() {
        return (nota1 + nota2) / 2;
    }

    public void exibirResultado() {
        double media = calcularMedia();
        String situacao = media >= 7.0 ? "Aprovado" : "Reprovado";
        System.out.println("Aluno: " + nome);
        System.out.printf("Média: %.1f%n", media);
        System.out.println("Situação: " + situacao);
        System.out.println("---------------------------");
    }

    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Ana Souza", 8.0, 7.5);
        Aluno aluno2 = new Aluno("Bruno Lima", 5.0, 6.0);

        aluno1.exibirResultado();
        aluno2.exibirResultado();
    }
}
