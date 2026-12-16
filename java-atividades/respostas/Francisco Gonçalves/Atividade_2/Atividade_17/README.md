# Atividade 17 — Estilo FGV — 2023

**Enunciado:**
Considere a seguinte representação de uma classe UML:

    Aluno
    - nome : String
    - matricula : int
    + getNome() : String
    + estudar() : void

Com base nessa representação, é correto afirmar que:

- **a)** Os atributos `nome` e `matricula` são públicos.
- **b)** O método `estudar()` retorna obrigatoriamente um texto.
- **c)** Os atributos são privados e os métodos apresentados são públicos.
- **d)** A classe não possui atributos.
- **e)** O método `getNome()` é privado e não retorna valores.

---

## Resposta Correta: **c) Os atributos são privados e os métodos apresentados são públicos.**

**Comentário:**
Os atributos `nome` e `matricula` estão marcados com o símbolo `-`, indicando visibilidade **privada** (`private`), enquanto os métodos `getNome()` e `estudar()` representam a interface **pública** (`+` / `public`) da classe. Além disso, `estudar()` tem retorno `void` (sem retorno) e `getNome()` retorna uma `String`.
