# Diagrama UML - Atividade 4

```mermaid
classDiagram
    class Produto {
        -String nome
        -double preco
        +Produto(String nome, double preco)
        +getNome() String
        +getPreco() double
        +calcularDesconto() double
        +exibirProduto() void
    }
    class ProdutoEletronico {
        -int garantiaMeses
        +ProdutoEletronico(String nome, double preco, int garantiaMeses)
        +getGarantiaMeses() int
        +calcularDesconto() double
        +exibirProduto() void
    }
    class ProdutoAlimenticio {
        -String dataValidade
        +ProdutoAlimenticio(String nome, double preco, String dataValidade)
        +getDataValidade() String
        +calcularDesconto() double
        +exibirProduto() void
    }
    Produto <|-- ProdutoEletronico
    Produto <|-- ProdutoAlimenticio
```
