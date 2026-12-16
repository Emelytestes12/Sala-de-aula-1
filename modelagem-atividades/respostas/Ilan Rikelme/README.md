# Modelagem UML - Sistema de Biblioteca

Diagrama de sequência do processo de empréstimo de um exemplar.

## Sequência ##

1. O usuário solicita o empréstimo.
2. O sistema verifica a disponibilidade do exemplar.
3. O sistema verifica se o usuário está autorizado a emprestar.
4. O empréstimo é registrado.
5. O sistema confirma a operação ao usuário.

Se o exemplar não estiver disponível, o sistema informa o usuário e o processo termina.

## Diagrama ##

```mermaid
sequenceDiagram
    actor U as Usuário
    participant S as Sistema
    participant E as Exemplar
    participant L as Empréstimo

    U->>S: solicitarEmpréstimo()
    S->>E: verificarDisponibilidade()
    E-->>S: disponível ou não

    alt Exemplar disponível
        S->>S: verificarAutorização()
        S->>L: registrarEmpréstimo()
        L-->>S: registrado
        S-->>U: confirmarOperação()
    else Exemplar indisponível
        S-->>U: informarIndisponibilidade()
    end
```

Autora: Marcia Ramos Luiz
