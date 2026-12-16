# UML — Atividade 7: Sistema de Biblioteca

```mermaid
classDiagram
    class MaterialBiblioteca {
        -String titulo
        -int anoPublicacao
        +MaterialBiblioteca(titulo: String, anoPublicacao: int)
        +getTitulo() String
        +setTitulo(titulo: String) void
        +getAnoPublicacao() int
        +setAnoPublicacao(anoPublicacao: int) void
        +calcularPrazoEmprestimo() int
        +exibirInformacoes() void
    }
    class Livro {
        -String autor
        +Livro(titulo: String, anoPublicacao: int, autor: String)
        +getAutor() String
        +setAutor(autor: String) void
        +calcularPrazoEmprestimo() int
        +exibirInformacoes() void
    }
    class Revista {
        -int edicao
        +Revista(titulo: String, anoPublicacao: int, edicao: int)
        +getEdicao() int
        +setEdicao(edicao: int) void
        +calcularPrazoEmprestimo() int
        +exibirInformacoes() void
    }
    MaterialBiblioteca <|-- Livro
    MaterialBiblioteca <|-- Revista
```
