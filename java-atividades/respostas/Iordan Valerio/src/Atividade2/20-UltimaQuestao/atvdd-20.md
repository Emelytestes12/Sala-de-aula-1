## Atividade 20 - Considere o código Java a seguir:

class Animal { public void emitirSom() { System.out.println("Som de animal"); } }

class Cachorro extends Animal { @Override public void emitirSom() { System.out.println("Au au!"); } }

public class Main { public static void main(String[] args) { Cachorro cachorro = new Cachorro(); cachorro.emitirSom(); } }

Com base nos conceitos de Programação Orientada a Objetos e no funcionamento do código apresentado, assinale a alternativa correta.

a) O código apresenta erro de compilação, pois uma subclasse não pode possuir um método com o mesmo nome da superclasse.
b) A classe Cachorro herda da classe Animal e sobrescreve o método emitirSom(), fazendo com que a mensagem "Au au!" seja exibida.
c) A palavra-chave extends é utilizada para criar objetos da classe Animal.
d) A anotação @Override impede que o método emitirSom() seja executado na subclasse.
e) O programa exibirá a mensagem "Som de animal", pois os métodos da superclasse sempre possuem prioridade sobre os métodos das subclasses.

# A ALTERNATIVA CORRETA É A LETRA B