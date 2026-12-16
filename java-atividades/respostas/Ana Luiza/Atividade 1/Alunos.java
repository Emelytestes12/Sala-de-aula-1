public class Alunos {
    String nome;
    double nota1;
    double nota2;

    double calcularMedia() {
        return (nota1 + nota2)/2;
    }

    void exibirNotas() {
        double media = calcularMedia();

        System.out.println("Nome: " + nome);
        System.out.println("Média " + media);

    if(media >=7.0) {
        System.out.println("Aprovado");
    } else {
        System.out.println("Reprovado");
    }
}

public static void main(String[] args) {
        Alunos aluno1 = new Alunos();
        aluno1.nome = "Ana Luiza";
        aluno1.nota1 = 9.0;
        aluno1.nota2 = 10.0;

        Alunos aluno2 = new Alunos();
        aluno2.nome = "Reuel Rodrigues";
        aluno2.nota1 = 5.0;
        aluno2.nota2 = 6.0;

        aluno1.exibirNotas();
        aluno2.exibirNotas();
    }
}

