# Exercício de Modelagem UML — Sistema de Biblioteca

## Etapa 1 — Identificação dos requisitos

### 1. Qual é o principal problema que o sistema pretende resolver?

**O sistema pretende resolver as dificuldades causadas pelo controle manual dos empréstimos da biblioteca, facilitando o acompanhamento dos livros disponíveis, dos usuários cadastrados e das datas de devolução.**

### 2. Quem serão os atores que interagirão com o sistema?

- **Usuário:** consulta livros, realiza empréstimos e devolve exemplares.
- **Bibliotecário:** cadastra livros, controla os exemplares e consulta os empréstimos em atraso.

### 3. Identifique pelo menos cinco requisitos funcionais.

1. *O sistema deve permitir consultar os livros cadastrados.*
2. *O sistema deve permitir realizar empréstimos de exemplares disponíveis.*
3. *O sistema deve permitir registrar a devolução de exemplares.*
4. *O sistema deve permitir que o bibliotecário cadastre livros.*
5. *O sistema deve permitir que o bibliotecário consulte os empréstimos em atraso.*
6. *O sistema deve verificar a disponibilidade dos exemplares antes de realizar um empréstimo.*

### 4. Identifique dois requisitos não funcionais.

1. **Desempenho:** *o sistema deve apresentar os resultados das consultas em um tempo adequado.*
2. **Segurança:** *o acesso às funções de gerenciamento deve ser restrito a pessoas autorizadas.*

### 5. Quais regras de negócio devem ser consideradas para o empréstimo de livros?

- *Somente usuários cadastrados e autorizados podem realizar empréstimos.*
- *Apenas exemplares disponíveis podem ser emprestados.*
- *Todo empréstimo deve registrar a data do empréstimo e a data prevista para devolução.*
- *Um exemplar não pode ser emprestado para duas pessoas ao mesmo tempo.*
- *Após a devolução, a disponibilidade do exemplar deve ser atualizada.*
- *Empréstimos cuja data de devolução já passou devem ser identificados como atrasados.*

---

## Etapa 2 — Diagrama de Casos de Uso

**O diagrama deve apresentar os atores **Usuário** e **Bibliotecário** e os seguintes casos de uso:**

- *Consultar livros.*
- *Realizar empréstimo.*
- *Devolver exemplar.*
- *Cadastrar livro.*
- *Consultar empréstimos em atraso.*

---

## Etapa 3 — Diagrama de Classes

### 1. Quais métodos cada classe deverá possuir?

- **Livro:** *cadastrarLivro(), excluirLivro(), exibirDetalhes() e consultarLivro().*
- **Exemplar:** *verificarDisponibilidade() e atualizarDisponibilidade().*
- **Usuário:** *consultarLivros(), realizarEmprestimo() e devolverExemplar().*
- **Empréstimo:** *registrarEmprestimo(), registrarDevolucao(), verificarAtraso() e calcularDataDevolucao().*

### 2. Qual é o relacionamento entre Livro e Exemplar?

**Um livro pode possuir vários exemplares, enquanto cada exemplar pertence a um único livro. Portanto, o relacionamento é de um para muitos (1 para 0..*).**

### 3. Qual é o relacionamento entre Usuário e Empréstimo?

**Um usuário pode realizar vários empréstimos, mas cada empréstimo está associado a um único usuário. Portanto, o relacionamento é de um para muitos (1 para 0..*).**

### 4. Um usuário pode ter vários empréstimos?

**Sim. Um usuário pode realizar vários empréstimos ao longo do tempo, respeitando as regras da biblioteca.**

### 5. Como representar as multiplicidades entre as classes?

- **Livro — Exemplar:** *1 para 0..*.
- **Usuário — Empréstimo:** *1 para 0..*.
- **Exemplar — Empréstimo:** *1 para 0.. ao longo do tempo, pois um exemplar pode aparecer em vários registros de empréstimo, mas cada registro corresponde a um único exemplar.*

---

## Etapa 4 — Diagrama de Sequência

**O diagrama representa o processo de empréstimo de um exemplar, incluindo a situação em que o exemplar não está disponível e a situação em que o usuário não está autorizado.**

### Processo:

1. *O usuário solicita o empréstimo.*
2. *O sistema verifica a disponibilidade do exemplar.*
3. *O sistema verifica se o usuário está autorizado.*
4. *Se o usuário estiver autorizado, o empréstimo é registrado.*
5. *O sistema atualiza a disponibilidade do exemplar.*
6. *O sistema confirma o empréstimo ao usuário.*
7. *Caso o exemplar não esteja disponível, o sistema informa ao usuário.*
8. *Caso o usuário não esteja autorizado, o sistema informa que o empréstimo não pode ser realizado.*