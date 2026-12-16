# Respostas — Atividades 11 a 20

| Atividade | Resposta |
|-----------|----------|
| 11 | **b** |
| 12 | **c** |
| 13 | **e** |
| 14 | **a** |
| 15 | **d** |
| 16 | **b** |
| 17 | **c** |
| 18 | **a** |
| 19 | **e** |
| 20 | **b** |

## Justificativas

**11 — b)** Classe é um modelo (molde) que define os atributos e os comportamentos dos objetos. A alternativa "a" descreve um objeto (instância), não uma classe.

**12 — c) Encapsulamento.** O atributo `saldo` só pode ser alterado por meio de métodos (`depositar()` e `sacar()`), o que esconde o dado interno e controla o acesso a ele.

**13 — e) Herança.** `Professor` e `Aluno` reaproveitam atributos (`nome`, `cpf`) definidos na superclasse `Pessoa`. É uma relação do tipo "é um".

**14 — a) Polimorfismo.** A mesma operação (`emitirSom()`) se comporta de forma diferente conforme o objeto (`Cachorro` ou `Gato`).

**15 — d)** A UML é uma linguagem visual padronizada para especificar, visualizar e documentar sistemas. Não é linguagem de programação, nem compilador, nem se limita a bancos de dados ou interfaces.

**16 — b)** Na UML, `+` é público, `-` é privado e `#` é protegido.

**17 — c)** Os atributos `nome` e `matricula` têm `-` (privados), e os métodos `getNome()` e `estudar()` têm `+` (públicos). `estudar()` retorna `void` e `getNome()` retorna `String`.

**18 — a) 1 para 0..\*.** Cada empréstimo pertence a exatamente um usuário (1), e um usuário pode ter nenhum ou vários empréstimos (0..\*).

**19 — e)** Casos de uso mostram funcionalidades e atores, o diagrama de classes mostra classes e relacionamentos, e o diagrama de sequência mostra as interações ao longo do tempo. As demais alternativas usam "exclusivamente" ou "apenas" de forma errada.

**20 — b)** `Cachorro` herda de `Animal` e sobrescreve `emitirSom()`. Como o objeto é um `Cachorro`, o método executado é o da subclasse e imprime "Au au!". Não há erro de compilação (a), `extends` serve para herança (c), `@Override` não impede a execução (d), e a subclasse tem prioridade sobre a superclasse (e).
