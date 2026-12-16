package Atividade1.Questão7;

public class MainAluno {

    public static void main(String[] args) {

        Aluno aluno1 = new Aluno("Ana Helloyse", 9.5, 10.0);
        Aluno aluno2 = new Aluno("Jonathan", 10.0, 8.5);

        aluno1.exibirResultado();
        aluno1.calcularMedia();

        aluno2.exibirResultado();
        aluno2.calcularMedia();
    }
    
}
