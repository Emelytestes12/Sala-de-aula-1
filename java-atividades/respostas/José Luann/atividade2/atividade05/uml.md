# UML — Atividade 5: Sistema Bancário

```mermaid
classDiagram
    class ContaBancaria {
        -String titular
        -double saldo
        +ContaBancaria(titular: String, saldo: double)
        +getTitular() String
        +setTitular(titular: String) void
        +getSaldo() double
        +depositar(valor: double) void
        +sacar(valor: double) boolean
        +exibirSaldo() void
    }
    class ContaCorrente {
        -double taxaSaque
        +ContaCorrente(titular: String, saldo: double, taxaSaque: double)
        +getTaxaSaque() double
        +setTaxaSaque(taxaSaque: double) void
        +sacar(valor: double) boolean
    }
    class ContaPoupanca {
        -double taxaRendimento
        +ContaPoupanca(titular: String, saldo: double, taxaRendimento: double)
        +getTaxaRendimento() double
        +setTaxaRendimento(taxaRendimento: double) void
        +sacar(valor: double) boolean
    }
    ContaBancaria <|-- ContaCorrente
    ContaBancaria <|-- ContaPoupanca
```
