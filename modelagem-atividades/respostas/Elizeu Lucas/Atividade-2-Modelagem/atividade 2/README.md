# Atividade 2 — Modelagem de um Sistema de Biblioteca

**Aluno** — Elizeu Lucas Izidro Alves  
**Curso** — Análise e Desenvolvimento de Sistemas  
**Instituição** — UEPB  
**Professora** — Márcia Ramos Luiz

## Etapa 1 — Identificação dos requisitos

### 1. Qual é o principal problema que o sistema pretende resolver?

O registro manual dificulta saber quais exemplares estão disponíveis, quem está com cada exemplar e quando deve devolvê-lo. O sistema deve reunir essas informações e facilitar a identificação de atrasos.

### 2. Quem serão os atores que interagirão com o sistema?

O **Usuário** consulta livros, solicita empréstimos e devolve exemplares. O **Bibliotecário** cadastra os livros, controla os exemplares e consulta os empréstimos em atraso.

### 3. Identifique pelo menos cinco requisitos funcionais.

| Código | O sistema deve permitir que |
| --- | --- |
| RF01 | O usuário consulte livros e veja se há exemplares disponíveis. |
| RF02 | O usuário solicite o empréstimo de um exemplar e receba a confirmação ou o motivo da recusa. |
| RF03 | O usuário devolva um exemplar, com registro da data de devolução e atualização da disponibilidade. |
| RF04 | O bibliotecário cadastre livros com título, autor e ISBN. |
| RF05 | O bibliotecário vincule exemplares a um livro e consulte a situação de cada um pelo código. |
| RF06 | O bibliotecário consulte empréstimos em atraso, identificando o usuário, o exemplar e a data prevista de devolução. |

### 4. Identifique dois requisitos não funcionais.

Como o enunciado não define metas de qualidade, proponho os seguintes requisitos.

- **RNF01 — Desempenho.** Em um teste com 20 usuários simultâneos, pelo menos 95% das consultas ao acervo devem apresentar o resultado em até dois segundos.
- **RNF02 — Segurança.** Apenas o bibliotecário deve ter acesso ao cadastro de livros, ao controle de exemplares e à lista de empréstimos em atraso.

### 5. Quais regras de negócio devem ser consideradas para o empréstimo de livros?

O enunciado exige verificar a disponibilidade e a autorização do usuário. Para detalhar essas verificações e o controle dos prazos, proponho as seguintes regras.

- **RN01** — Cada empréstimo vincula um usuário cadastrado a um único exemplar.
- **RN02** — Só é possível emprestar um exemplar disponível. Ao registrar o empréstimo, o sistema marca o exemplar como indisponível, impedindo dois empréstimos ativos do mesmo exemplar.
- **RN03** — O usuário cadastrado pode fazer um novo empréstimo se não tiver nenhuma devolução em atraso.
- **RN04** — Todo empréstimo tem uma data prevista de devolução. O empréstimo fica em atraso a partir do dia seguinte a essa data se o exemplar ainda não tiver sido devolvido.
- **RN05** — A devolução encerra o empréstimo ativo, registra a data efetiva e torna o exemplar disponível novamente.

## Etapa 2 — Diagrama de Casos de Uso

![Casos de uso do usuário e do bibliotecário](casos-de-uso.png)

O caso de uso **Controlar exemplares** permite ao bibliotecário identificar cada cópia de um livro. Por exemplo, duas cópias do mesmo título têm códigos diferentes e podem estar em situações distintas.

## Etapa 3 — Diagrama de Classes

### 1. Quais métodos cada classe deverá possuir?

| Classe | Métodos e responsabilidades |
| --- | --- |
| `Livro` | `adicionarExemplar(codigo)` vincula uma nova cópia ao livro. `temExemplarDisponivel()` verifica se há pelo menos uma cópia livre. |
| `Exemplar` | `estaDisponivel()` consulta a situação da cópia. `marcarEmprestado()` e `marcarDisponivel()` atualizam essa situação. |
| `Usuario` | `temAtraso(hoje)` verifica se há empréstimos vencidos e em aberto. `podeEmprestar(hoje)` verifica se o usuário cadastrado está autorizado a fazer outro empréstimo. |
| `Emprestimo` | `registrar(inicio, prazo)` registra a data do empréstimo e a data limite. `devolver(data)` registra a devolução. `estaEmAtraso(hoje)` verifica se o prazo venceu e a devolução continua pendente. |

O atributo `dataPrevista` guarda a data limite. Já `dataDevolucao` fica sem valor até a entrega do exemplar. Essa distinção permite identificar atrasos e manter o prazo original no histórico.

### 2. Qual é o relacionamento entre Livro e Exemplar?

É uma associação de um para muitos. Cada exemplar pertence a um único livro. Considerei que o bibliotecário pode cadastrar o livro antes de incluir a primeira cópia. Usei associação simples porque o enunciado não define o que acontece com os exemplares se o cadastro do livro for excluído.

### 3. Qual é o relacionamento entre Usuário e Empréstimo?

É uma associação de um para muitos. Um usuário pode ter vários registros de empréstimo, e cada registro identifica um único usuário.

### 4. Um usuário pode ter vários empréstimos?

Sim. Ele pode ter vários empréstimos no histórico e, pelas regras propostas, pode manter mais de um em aberto para exemplares diferentes, desde que esteja autorizado ao solicitar cada empréstimo.

### 5. Como representar as multiplicidades entre as classes?

A multiplicidade aparece junto à classe que está sendo contada. O símbolo `1` indica exatamente um e `0..*` indica zero ou mais.

| Associação | Interpretação |
| --- | --- |
| Livro `1` — `0..*` Exemplar | Um livro pode ter zero ou mais exemplares. Cada exemplar pertence a um livro. |
| Usuario `1` — `0..*` Emprestimo | Um usuário pode ter zero ou mais empréstimos. Cada empréstimo pertence a um usuário. |
| Exemplar `1` — `0..*` Emprestimo | Um exemplar pode aparecer em vários empréstimos ao longo do tempo. Cada empréstimo envolve apenas um exemplar. |

A última associação inclui o histórico completo. A RN02 limita a um o número de empréstimos ativos por exemplar.

![Classes, atributos, métodos e multiplicidades do sistema de biblioteca](classes.png)

## Etapa 4 — Diagrama de Sequência

![Solicitação de empréstimo com verificação de disponibilidade e autorização](sequencia.png)

O participante **Usuário** representa a pessoa que faz o pedido. O objeto **: Usuario** representa seu cadastro no sistema. Se o exemplar estiver indisponível, o sistema informa o usuário e encerra a solicitação. Se estiver disponível, o sistema verifica a autorização. Somente com a autorização o sistema registra o empréstimo, atualiza a situação do exemplar e confirma a operação.
