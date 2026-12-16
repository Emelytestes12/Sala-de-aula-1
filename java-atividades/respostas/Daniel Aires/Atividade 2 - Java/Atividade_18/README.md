# Atividade 18 — Estilo VUNESP — 2024

**Enunciado:**
Em um sistema de biblioteca, uma classe `Usuario` está relacionada à classe `Emprestimo`. Um usuário pode realizar vários empréstimos, enquanto cada empréstimo pertence a um único usuário. Em um diagrama de classes UML, a multiplicidade mais adequada para esse relacionamento, considerando que um usuário pode não ter realizado nenhum empréstimo, é:

- **a)** `1` para `0..*`.
- **b)** `1` para `1`.
- **c)** `0..1` para `0..1`.
- **d)** `*` para `*`, obrigatoriamente.
- **e)** `1` para `1..1`, exclusivamente.

---

## Resposta Correta: **a) `1` para `0..*`.**

**Comentário:**
Do lado de `Usuario`, cada empréstimo pertence obrigatoriamente a **1** único usuário (`1`). Do lado de `Emprestimo`, como um usuário pode ter zero (nenhum) ou vários empréstimos registrados, a multiplicidade é **`0..*`**.
