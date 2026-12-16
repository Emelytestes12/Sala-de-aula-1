# Exercício de Modelagem UML — Sistema de Biblioteca

**Aluna:** Andresa Vitória de França Araújo
**Curso:** Análise e Desenvolvimento de Sistemas — UEPB
**Disciplina:** Aula 4 — Noções de UML (Profa. Marcia Ramos Luiz)

---

## 1. Situação-problema

Uma instituição de ensino quer informatizar sua biblioteca. Hoje os empréstimos são registrados manualmente, o que dificulta o controle dos livros disponíveis, dos usuários cadastrados e das datas de devolução. O usuário consulta livros, realiza empréstimos e devoluções. O bibliotecário cadastra livros, controla exemplares e consulta empréstimos em atraso.

---

## 2. Etapa 1 — Identificação dos requisitos

**1. Qual é o principal problema que o sistema pretende resolver?**
O controle manual dos empréstimos, que dificulta saber quais livros estão disponíveis, quais usuários estão cadastrados e quando cada exemplar deve ser devolvido.

**2. Quem são os atores?**
- Usuário
- Bibliotecário

**3. Requisitos funcionais**

| Código | Requisito |
|--------|-----------|
| RF01 | O sistema deve permitir consultar livros |
| RF02 | O sistema deve permitir realizar empréstimo de exemplar |
| RF03 | O sistema deve permitir registrar a devolução de exemplar |
| RF04 | O sistema deve permitir ao bibliotecário cadastrar livros |
| RF05 | O sistema deve permitir ao bibliotecário controlar exemplares |
| RF06 | O sistema deve permitir ao bibliotecário consultar empréstimos em atraso |

**4. Requisitos não funcionais**

| Código | Requisito |
|--------|-----------|
| RNF01 | Segurança: cadastro e controle de exemplares acessíveis apenas ao bibliotecário, mediante login e senha |
| RNF02 | Desempenho: a consulta de livros deve responder em poucos segundos |

**5. Regras de negócio do empréstimo**
- Só pode ser emprestado um exemplar disponível.
- O usuário precisa estar cadastrado e sem empréstimos em atraso.
- Cada usuário tem um limite de empréstimos simultâneos (ex.: 3).
- Cada empréstimo tem prazo de devolução (ex.: 7 dias).
- Ao emprestar, o exemplar fica indisponível; ao devolver, volta a ficar disponível.

---

## 3. Etapa 2 — Diagrama de casos de uso

```mermaid
flowchart LR
    U(["👤 Usuário"])
    B(["👤 Bibliotecário"])

    subgraph SISTEMA["Sistema de biblioteca"]
        UC1([Consultar livros])
        UC2([Realizar empréstimo])
        UC3([Devolver exemplar])
        UC4([Cadastrar livro])
        UC5([Consultar empréstimos em atraso])
    end

    U --- UC1
    U --- UC2
    U --- UC3
    B --- UC4
    B --- UC5
```

---

## 4. Etapa 3 — Diagrama de classes

```mermaid
classDiagram
    class Livro {
        -String titulo
        -String autor
        -String isbn
        +cadastrar() void
        +buscar(titulo) Livro
        +atualizar() void
    }
    class Exemplar {
        -int codigo
        -boolean disponivel
        +emprestar() void
        +devolver() void
        +estaDisponivel() boolean
    }
    class Usuario {
        -String nome
        -String matricula
        +consultarLivros() List
        +solicitarEmprestimo() void
        +devolverExemplar() void
    }
    class Emprestimo {
        -Date dataEmprestimo
        -Date dataDevolucao
        +registrar() void
        +registrarDevolucao() void
        +estaAtrasado() boolean
    }

    Livro "1" -- "1..*" Exemplar : possui
    Usuario "1" -- "0..*" Emprestimo : realiza
    Exemplar "1" -- "0..*" Emprestimo : é emprestado
```

**Questões**

1. **Quais métodos cada classe deverá possuir?** Os que aparecem na parte de baixo de cada classe no diagrama.
2. **Relacionamento entre Livro e Exemplar:** associação de 1 para 1..*. Um livro (título) tem várias cópias físicas, e cada exemplar pertence a um único livro (também pode ser modelado como composição).
3. **Relacionamento entre Usuário e Empréstimo:** associação de 1 para 0..*. Um usuário realiza vários empréstimos e cada empréstimo é de um único usuário.
4. **Um usuário pode ter vários empréstimos?** Sim, limitado pela regra de negócio (ex.: 3 ao mesmo tempo).
5. **Como representar as multiplicidades?** Com a notação nas pontas de cada linha: `1`, `0..*` (zero ou mais) e `1..*` (um ou mais).

---

## 5. Etapa 4 — Diagrama de sequência (empréstimo de um exemplar)

```mermaid
sequenceDiagram
    autonumber
    actor U as Usuário
    participant S as Sistema
    participant E as Exemplar

    U->>S: solicitar empréstimo
    S->>E: verificar disponibilidade
    E-->>S: disponível / indisponível

    alt exemplar disponível
        S->>S: verificar se o usuário está autorizado
        S->>S: registrar empréstimo
        S->>E: marcar como indisponível
        S-->>U: confirmar empréstimo
    else exemplar indisponível
        S-->>U: informar que o exemplar não está disponível
    end
```
