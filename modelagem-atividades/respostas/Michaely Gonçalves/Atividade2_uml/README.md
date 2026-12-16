# Exercício de Modelagem UML — Sistema de Biblioteca

**Aluna:** Michaely Gonçalves Cariolano    
**Atividade:** Modelagem UML — Sistema de Biblioteca. Programação Orientada a Objetos (Java)

## Etapa 1 — Identificação dos requisitos

### 1. Qual é o principal problema que o sistema pretende resolver?
Substituir o registro manual dos empréstimos, que dificulta o controle dos livros disponíveis no acervo, o acompanhamento dos usuários cadastrados e o monitoramento das datas de devolução.

### 2. Quem são os atores que interagem com o sistema?
- **Usuário (aluno/leitor):** consulta livros, realiza empréstimos e devolve exemplares.
- **Bibliotecário:** auxilia nos empréstimos e devoluções, cadastra livros e acompanha os empréstimos em atraso.

### 3. Identifique pelo menos cinco requisitos funcionais.
- **RF01:** Permitir que o usuário consulte os livros do acervo.
- **RF02:** Permitir a realização de empréstimos de exemplares.
- **RF03:** Permitir o registro da devolução de exemplares.
- **RF04:** Permitir que o bibliotecário cadastre novos livros no sistema.
- **RF05:** Permitir que o bibliotecário controle a disponibilidade dos exemplares e consulte empréstimos em atraso.

### 4. Identifique dois requisitos não funcionais.
- **RNF01 — Usabilidade:** A interface de busca de livros deve ser simples e intuitiva, facilitando a consulta.
- **RNF02 — Segurança/Integridade:** Apenas o bibliotecário autenticado pode cadastrar livros ou alterar o status dos exemplares.

### 5. Quais regras de negócio devem ser consideradas para o empréstimo de livros?
- **RN01:** Um exemplar só pode ser emprestado se estiver disponível.
- **RN02:** O usuário deve estar regularmente cadastrado e sem pendências ou atrasos para realizar um novo empréstimo.

## Etapa 2 — Diagrama de Casos de Uso

O diagrama apresenta os atores **Usuário** e **Bibliotecário** e as funcionalidades de consultar livros, realizar empréstimo, devolver exemplar, cadastrar livro e consultar empréstimos em atraso.

![Diagrama de Casos de Uso](diagramas/casos.png)

## Etapa 3 — Diagrama de Classes

Foram identificadas quatro classes:
- **Livro:** título, autor e ISBN.
- **Exemplar:** código e disponibilidade.
- **Usuario:** nome e matrícula.
- **Emprestimo:** data do empréstimo e data de devolução.

### Métodos
Os métodos de cada classe estão representados no diagrama de classes.

![Diagrama de Classes](diagramas/classes.png)

### Relacionamentos
1. **Livro e Exemplar:** um livro possui um ou vários exemplares. Cada exemplar pertence a um único livro. Relação 1 para 1..*.
2. **Usuário e Empréstimo:** um usuário pode ter nenhum ou vários empréstimos. Cada empréstimo pertence a um único usuário. Relação 1 para 0..*.
3. **Exemplar e Empréstimo:** um exemplar pode aparecer em nenhum ou vários registros de empréstimo ao longo do tempo. Cada empréstimo refere-se a um único exemplar. Relação 1 para 0..*.

### Um usuário pode ter vários empréstimos?
Sim. Um mesmo usuário pode realizar vários empréstimos ao longo do tempo, respeitando as regras da biblioteca.

## Etapa 4 — Diagrama de Sequência

O processo começa quando o usuário solicita um empréstimo. O sistema verifica se o exemplar está disponível e se o usuário está autorizado. Se as verificações forem positivas, o empréstimo é registrado e confirmado. Caso o exemplar não esteja disponível, o sistema informa ao usuário.

![Diagrama de Sequência](diagramas/sequencia.png)