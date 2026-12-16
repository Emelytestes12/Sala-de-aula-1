package NotasAlunos;

public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Gustavo";
        aluno1.nota1 = 8.0;
        aluno1.nota2 = 4.0;
        aluno1.calcularMedia();
        aluno1.exibirResultado();

        Aluno aluno2 = new Aluno();
        aluno1.nome = "Clarissa";
        aluno2.nota1 = 10.0;
        aluno2.nota2 = 8.0;
        aluno2.calcularMedia();
        aluno2.exibirResultado();
    }
}
