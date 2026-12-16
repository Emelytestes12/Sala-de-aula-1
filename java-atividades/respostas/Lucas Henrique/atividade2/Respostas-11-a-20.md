# Respostas — Atividades 11 a 20

| Atividade | Resposta |
|---|---|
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

**11 — b)** Uma classe é um modelo (molde) que define os atributos e os comportamentos (métodos) dos objetos. O objeto é a instância criada a partir dela.

**12 — c)** O saldo só pode ser alterado pelos métodos `depositar()` e `sacar()`, ou seja, o atributo fica protegido e o acesso é controlado. Isso é encapsulamento.

**13 — e)** `Professor` e `Aluno` reaproveitam os atributos `nome` e `cpf` definidos na classe `Pessoa`. Isso é herança (relação "é um").

**14 — a)** O mesmo método `emitirSom()` tem comportamentos diferentes dependendo do objeto (`Cachorro` ou `Gato`). Isso é polimorfismo.

**15 — d)** A UML é uma linguagem visual padronizada usada para especificar, visualizar e documentar sistemas. Ela não é linguagem de programação nem compilador.

**16 — b)** Na UML: `+` é público, `-` é privado e `#` é protegido.

**17 — c)** Os atributos `nome` e `matricula` têm `-`, então são privados. Os métodos `getNome()` e `estudar()` têm `+`, então são públicos.

**18 — a)** Um usuário pode ter nenhum ou vários empréstimos (`0..*`), e cada empréstimo pertence a exatamente um usuário (`1`). Logo: 1 para 0..*.

**19 — e)** Casos de uso mostram funcionalidades e atores; o diagrama de classes mostra classes e relacionamentos; o diagrama de sequência mostra as interações ao longo do tempo.

**20 — b)** `Cachorro` herda de `Animal` (`extends`) e sobrescreve `emitirSom()` com `@Override`. Como o objeto criado é um `Cachorro`, o programa exibe "Au au!".
