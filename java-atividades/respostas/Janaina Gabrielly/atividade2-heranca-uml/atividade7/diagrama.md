# Diagrama UML - Atividade 7

```mermaid
classDiagram
    class MaterialBiblioteca {
        -String titulo
        -int anoPublicacao
        +MaterialBiblioteca(String titulo, int anoPublicacao)
        +getTitulo() String
        +getAnoPublicacao() int
        +exibirInformacoes() void
        +calcularPrazoEmprestimo() int
    }
    class Livro {
        -String autor
        +Livro(String titulo, int anoPublicacao, String autor)
        +getAutor() String
        +exibirInformacoes() void
        +calcularPrazoEmprestimo() int
    }
    class Revista {
        -int edicao
        +Revista(String titulo, int anoPublicacao, int edicao)
        +getEdicao() int
        +exibirInformacoes() void
        +calcularPrazoEmprestimo() int
    }
    MaterialBiblioteca <|-- Livro
    MaterialBiblioteca <|-- Revista
```
