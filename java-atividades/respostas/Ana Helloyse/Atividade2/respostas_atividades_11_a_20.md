# Respostas — Atividades 11 a 20

| Atividade | Banca / Ano | Resposta |
|-----------|-------------|----------|
| 11 | FCC — 2020 | **b** |
| 12 | FGV — 2023 | **c** |
| 13 | VUNESP — 2022 | **e** |
| 14 | AOCP — 2024 | **a** |
| 15 | Cebraspe — 2021 | **d** |
| 16 | FCC — 2022 | **b** |
| 17 | FGV — 2023 | **c** |
| 18 | VUNESP — 2024 | **a** |
| 19 | Quadrix — 2023 | **e** |
| 20 | Código Java | **b** |

---

## Atividade 11 — Alternativa **b**
Uma classe é um **modelo** (molde) que define os atributos e os comportamentos dos objetos. A alternativa (a) descreve um *objeto* (instância), não uma classe. As demais não têm relação com o conceito.

## Atividade 12 — Alternativa **c**
O atributo `saldo` só pode ser alterado por meio de `depositar()` e `sacar()`: os dados ficam protegidos e o acesso é controlado por métodos. Isso é **encapsulamento**.

## Atividade 13 — Alternativa **e**
`Professor` e `Aluno` herdam os atributos `nome` e `cpf` da classe `Pessoa`. Esse relacionamento "é um" (generalização/especialização) caracteriza **herança**.

## Atividade 14 — Alternativa **a**
A mesma operação (`emitirSom()`) com comportamentos diferentes conforme o objeto (`Cachorro` ou `Gato`) é o **polimorfismo**.

## Atividade 15 — Alternativa **d**
A UML é uma **linguagem visual padronizada** para especificar, visualizar e documentar sistemas. Não é linguagem de programação, não serve só para bancos de dados nem só para interfaces gráficas, e não é um compilador.

## Atividade 16 — Alternativa **b**
Em diagramas de classes UML: `+` = **público**, `-` = **privado**, `#` = **protegido**.

## Atividade 17 — Alternativa **c**
Na classe `Aluno`, os atributos `nome` e `matricula` têm o símbolo `-` (**privados**) e os métodos `getNome()` e `estudar()` têm o símbolo `+` (**públicos**).

## Atividade 18 — Alternativa **a**
Um usuário pode ter vários empréstimos (inclusive nenhum) e cada empréstimo pertence a um único usuário. Multiplicidade: **1 (Usuario) para 0..\* (Emprestimo)**.

## Atividade 19 — Alternativa **e**
- Diagrama de casos de uso: funcionalidades e atores.
- Diagrama de classes: classes e relacionamentos.
- Diagrama de sequência: interações ao longo do tempo.

## Atividade 20 — Alternativa **b**
`Cachorro` herda de `Animal` (`extends`) e sobrescreve `emitirSom()` com `@Override`. Como o objeto criado é um `Cachorro`, o método executado é o da subclasse e o programa exibe **"Au au!"**.

- (a) Falsa: uma subclasse pode, sim, ter método com o mesmo nome (é exatamente a sobrescrita).
- (c) Falsa: `extends` indica herança, não cria objetos (quem cria é `new`).
- (d) Falsa: `@Override` apenas indica/verifica a sobrescrita; não impede a execução.
- (e) Falsa: quando o método é sobrescrito, o da subclasse tem prioridade sobre o da superclasse.
