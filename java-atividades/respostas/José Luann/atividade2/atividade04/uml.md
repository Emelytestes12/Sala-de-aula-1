# UML — Atividade 4: Sistema de Produtos

```mermaid
classDiagram
    class Produto {
        -String nome
        -double preco
        +Produto(nome: String, preco: double)
        +getNome() String
        +setNome(nome: String) void
        +getPreco() double
        +setPreco(preco: double) void
        +calcularDesconto() double
        +exibirProduto() void
    }
    class ProdutoEletronico {
        -int garantiaMeses
        +ProdutoEletronico(nome: String, preco: double, garantiaMeses: int)
        +getGarantiaMeses() int
        +setGarantiaMeses(garantiaMeses: int) void
        +calcularDesconto() double
        +exibirProduto() void
    }
    class ProdutoAlimenticio {
        -String dataValidade
        +ProdutoAlimenticio(nome: String, preco: double, dataValidade: String)
        +getDataValidade() String
        +setDataValidade(dataValidade: String) void
        +calcularDesconto() double
        +exibirProduto() void
    }
    Produto <|-- ProdutoEletronico
    Produto <|-- ProdutoAlimenticio
```
