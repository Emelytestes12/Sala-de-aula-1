# Atividade 2 — Noções de UML

**Aluna:** Karla Geovana Gomes Trajano

## Exercício 1

O código da classe `Carro` e da `Main` está na pasta `exercicio1-carro`.

---

# Sistema de Biblioteca

## Etapa 1 — Requisitos

**1. Qual é o principal problema que o sistema pretende resolver?**

Controlar os livros, os empréstimos e as devoluções da biblioteca, evitando perdas e atrasos.

**2. Quem são os atores?**

Usuário e Bibliotecário.

**3. Requisitos funcionais**

- RF01: cadastrar livros.
- RF02: consultar livros.
- RF03: cadastrar usuários.
- RF04: registrar empréstimos.
- RF05: registrar devoluções.

**4. Requisitos não funcionais**

- RNF01: as consultas devem responder em até 3 segundos.
- RNF02: só o bibliotecário com login pode cadastrar livros.

**5. Regras de negócio do empréstimo**

- Só pode emprestar exemplar disponível.
- O usuário precisa estar cadastrado e sem atraso.
- Cada empréstimo tem uma data de devolução.
- Cada usuário tem um limite de livros emprestados.

---

## Etapa 2 — Casos de uso

![Diagrama de casos de uso](casos-de-uso.png)

---

## Etapa 3 — Diagrama de classes

![Diagrama de classes](diagrama-de-classes.png)

**1. Quais métodos cada classe deve ter?**

- Livro: `consultarDados()`
- Exemplar: `emprestar()` e `devolver()`
- Usuário: `consultarDados()`
- Empréstimo: `registrar()`

**2. Qual é o relacionamento entre Livro e Exemplar?**

Associação. Um livro tem vários exemplares (1 para 1..*).

**3. Qual é o relacionamento entre Usuário e Empréstimo?**

Associação. Um usuário realiza empréstimos (1 para 0..*).

**4. Um usuário pode ter vários empréstimos?**

Sim.

**5. Como representar as multiplicidades?**

Com números nas pontas da linha, como `1`, `0..1`, `1..*` e `0..*`.

---

## Etapa 4 — Diagrama de sequência

![Diagrama de sequência](diagrama-de-sequencia.png)
