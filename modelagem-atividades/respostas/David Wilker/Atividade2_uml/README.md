# Exercício de Modelagem UML – Sistema de Biblioteca

Atividade prática de Análise e Projeto Orientado a Objetos (APOO) contemplando o levantamento de requisitos e os diagramas de Casos de Uso, Classes e Sequência.

---

## Etapa 1 – Identificação dos requisitos

### 1. Qual é o principal problema que o sistema pretende resolver?  
   Substituir o registro manual dos empréstimos, que atualmente dificulta o controle dos livros disponíveis no acervo, o acompanhamento dos usuários cadastrados e o monitoramento das datas de devolução.  
     
### 2. Quem são os atores que interagem com o sistema?  
   O Usuário (aluno/leitor) e o Bibliotecário.  
     
### 3. Identifique pelo menos cinco requisitos funcionais.  
* RF01: Permitir que o usuário consulte os livros do acervo.  
* RF02: Permitir a realização de empréstimos de exemplares.  
* RF03: Permitir o registro da devolução de exemplares.  
* RF04: Permitir que o bibliotecário cadastre novos livros no sistema.  
* RF05: Permitir que o bibliotecário controle os exemplares (disponibilidade/quantidade) e consulte empréstimos em atraso.  
    
### 4. Identifique dois requisitos não funcionais.  
* RNF01 (Usabilidade): A interface de busca de livros deve ser simples e intuitiva para facilitar a consulta rápida pelos usuários.  
* RNF02 (Segurança/Integridade): Apenas o bibliotecário autenticado pode cadastrar livros ou alterar o status dos exemplares.  
    
### 5. Quais regras de negócio devem ser consideradas para o empréstimo de livros?  
* RN01: Um exemplar só pode ser emprestado se estiver com o status "disponível" (não emprestado no momento).  
* RN02: O usuário deve estar regularmente cadastrado e sem pendências ou atrasos para estar autorizado a realizar um novo empréstimo.  
  


## Etapa 2 – Diagrama de Casos de Uso

### 1. Atividade: Desenhe um diagrama contendo os atores Usuário e Bibliotecário, com os seguintes casos de uso: consultar livros, realizar empréstimo, devolver exemplar, cadastrar livro e consultar empréstimos em atraso.


   ![Casos de Uso](<diagramas/casos.png>)


## Etapa 3 – Diagrama de Classes  
O diagrama de classes representa a estrutura do sistema por meio de classes, atributos, operações e relacionamentos.

### 1. Tarefa: identifique e modele as seguintes classes:  
* Classe Exemplos de atributos  
* Livro título, autor, ISBN  
* Exemplar código, disponível  
* Usuário nome, matrícula  
* Empréstimo DataEmpréstimo, dataDevolução
  
![Diagrama de Classes](diagramas/classes.png)

### 1. Quais métodos cada classe deverá possuir?  
   Respondido no diagrama acima.  
     
### 2. Qual é o relacionamento entre Livro e Exemplar?  
   É uma agregação (ou Composição, dependendo do rigor da biblioteca: se o livro deixa de existir no catálogo, seus exemplares físicos deixam de fazer sentido no sistema — por isso o slide final de exemplo usa composição/agregação entre Livro e Exemplar).  
### 3. Qual é o relacionamento entre Usuário e Empréstimo?  
   um usuário realiza/possui nenhum ou vários empréstimos  
     
### 4. Um usuário pode ter vários empréstimos?  
   Sim. Ao longo do tempo (ou simultaneamente, dependendo da regra da biblioteca), um mesmo usuário pode registrar vários empréstimos.  
     
### 5. Como representar as multiplicidades entre as classes?  
   Livro (1) — (1..\*) Exemplar: Um título de livro possui um ou vários exemplares físicos na estante, e cada exemplar pertence a apenas um livro.  
     
   Usuário (1) — (0..\*) Empréstimo: Um usuário pode ter zero ou muitos empréstimos, mas cada empréstimo está vinculado a exatamente um usuário.  
     
   Exemplar (1) — (0..\*) Empréstimo: Um exemplar pode aparecer em vários registros de empréstimo ao longo do tempo (zero ou muitos), e cada empréstimo refere-se a um exemplar específico.

## Etapa 4 – Diagrama de Sequência  
### Tarefa: represente o processo de empréstimo de um exemplar, considerando a seguinte sequência:

1. O usuário solicita o empréstimo.  
2. O sistema verifica a disponibilidade do exemplar.  
3. O sistema verifica se o usuário está autorizado a emprestar.  
4. O empréstimo é registrado.  
5. O sistema confirma a operação ao usuário.

Inclua também o que acontece quando o exemplar não está disponível.

![Diagrama de Sequência](diagramas/sequencia.png)