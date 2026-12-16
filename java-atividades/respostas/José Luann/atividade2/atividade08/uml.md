# UML — Atividade 8: Sistema de Pagamentos

```mermaid
classDiagram
    class Pagamento {
        -double valor
        +Pagamento(valor: double)
        +getValor() double
        +setValor(valor: double) void
        +processarPagamento() void
        +exibirComprovante() void
    }
    class PagamentoPix {
        -String chavePix
        +PagamentoPix(valor: double, chavePix: String)
        +getChavePix() String
        +setChavePix(chavePix: String) void
        +processarPagamento() void
        +exibirComprovante() void
    }
    class PagamentoCartao {
        -int numeroParcelas
        +PagamentoCartao(valor: double, numeroParcelas: int)
        +getNumeroParcelas() int
        +setNumeroParcelas(numeroParcelas: int) void
        +processarPagamento() void
        +exibirComprovante() void
    }
    Pagamento <|-- PagamentoPix
    Pagamento <|-- PagamentoCartao
```
