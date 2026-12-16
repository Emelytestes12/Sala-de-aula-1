public class Main {
    public static void main(String[] args) {
        Aluno aluno1 = new Aluno("Ana", 20, "Analise e Desenvolvimento de Sistemas", "2026001");
        Aluno aluno2 = new Aluno("Bruno", 22, "Ciencia de Dados", "2026002");
        Aluno aluno3 = new Aluno("Carla", 19, "Engenharia da Computacao", "2026003");

        aluno1.exibirDados();
        aluno2.exibirDados();
        aluno3.exibirDados();
    }
}
