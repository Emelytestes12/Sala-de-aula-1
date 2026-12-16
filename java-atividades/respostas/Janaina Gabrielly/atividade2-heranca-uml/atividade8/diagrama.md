# Diagrama UML - Atividade 8

```mermaid
classDiagram
    class Pagamento {
        -double valor
        +Pagamento(double valor)
        +getValor() double
        +processarPagamento() void
        +exibirComprovante() void
    }
    class PagamentoPix {
        -String chavePix
        +PagamentoPix(double valor, String chavePix)
        +getChavePix() String
        +processarPagamento() void
        +exibirComprovante() void
    }
    class PagamentoCartao {
        -int numeroParcelas
        +PagamentoCartao(double valor, int numeroParcelas)
        +getNumeroParcelas() int
        +processarPagamento() void
        +exibirComprovante() void
    }
    Pagamento <|-- PagamentoPix
    Pagamento <|-- PagamentoCartao
```
