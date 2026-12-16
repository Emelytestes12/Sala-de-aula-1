public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno();
        aluno1.nome = "Pedro";
        aluno1.nota1 = 8.0;
        aluno1.nota2 = 9.0;

        Aluno aluno2 = new Aluno();
        aluno2.nome = "Maria";
        aluno2.nota1 = 5.0;
        aluno2.nota2 = 6.0;

        aluno1.exibirResultado();
        aluno2.exibirResultado();
    }
}