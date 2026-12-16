# Atividades 11 a 20 — Programação Orientada a Objetos

## Atividade 11 — Estilo FCC — 2020
**Na programação orientada a objetos, uma classe pode ser compreendida como:**

**Resposta: B)** Um modelo que define atributos e comportamentos de objetos.

## Atividade 12 — Estilo FGV — 2023
**Considere um sistema bancário em que a classe ContaBancaria possui o atributo saldo, cujo valor somente pode ser alterado por meio dos métodos depositar() e sacar(). Essa abordagem representa principalmente o conceito de:**

**Resposta: C)** Encapsulamento.

## Atividade 13 — Estilo VUNESP — 2022
**Em um sistema de gerenciamento escolar, as classes Professor e Aluno compartilham atributos como nome e cpf, definidos em uma classe Pessoa. Esse relacionamento caracteriza:**

**Resposta: E)** Herança.

## Atividade 14 — Estilo Instituto AOCP — 2024
**Em um sistema orientado a objetos, as classes Cachorro e Gato apresentam implementações diferentes do método emitirSom(). O conceito que permite que a mesma operação apresente comportamentos diferentes conforme o objeto é denominado:**

**Resposta: A)** Polimorfismo.

## Atividade 15 — Estilo Cebraspe — 2021
**A Unified Modeling Language (UML) é amplamente utilizada na modelagem de sistemas orientados a objetos. Sobre a UML, assinale a alternativa correta.**

**Resposta: D)** É uma linguagem visual padronizada utilizada para especificar, visualizar e documentar sistemas.

## Atividade 16 — Estilo FCC — 2022
**Em um diagrama de classes UML, os símbolos +, - e # representam, respectivamente:**

**Resposta: B)** Público, privado e protegido.

## Atividade 17 — Estilo FGV — 2023
**Considere a seguinte representação de uma classe UML: Aluno**

**nome : String**

**matricula : int**

**getNome() : String**

**estudar() : void Com base nessa representação, é correto afirmar que:**

**Resposta: C)** Os atributos são privados e os métodos apresentados são públicos.

## Atividade 18 — Estilo VUNESP — 2024
**Em um sistema de biblioteca, uma classe Usuario está relacionada à classe Emprestimo. Um usuário pode realizar vários empréstimos, enquanto cada empréstimo pertence a um único usuário. Em um diagrama de classes UML, a multiplicidade mais adequada para esse relacionamento, considerando que um usuário pode não ter realizado nenhum empréstimo, é:**

**Resposta: A)** 1 para 0..*.

## Atividade 19 — Estilo Instituto Quadrix — 2023
**A UML possui diferentes tipos de diagramas utilizados para representar aspectos estruturais e comportamentais dos sistemas. Assinale a alternativa que relaciona corretamente os diagramas às suas finalidades.**

**Resposta: E)** Diagrama de casos de uso representa funcionalidades e atores; diagrama de classes representa classes e relacionamentos; diagrama de sequência representa interações ao longo do tempo.

## Atividade 20
**Considere o código Java a seguir:**

**class Animal { public void emitirSom() { System.out.println("Som de animal"); } }**

**class Cachorro extends Animal { @Override public void emitirSom() { System.out.println("Au au!"); } }**

**public class Main { public static void main(String[] args) { Cachorro cachorro = new Cachorro(); cachorro.emitirSom(); } }**

**Com base nos conceitos de Programação Orientada a Objetos e no funcionamento do código apresentado, assinale a alternativa correta.**


**Resposta: B)** A classe Cachorro herda da classe Animal e sobrescreve o método emitirSom(), fazendo com que a mensagem "Au au!" seja exibida.
