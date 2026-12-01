// ATIVIDADES DE JAVA - POO, HERANCA E POLIMORFISMO
// Todas as atividades de programacao (1 a 10) estao neste unico arquivo.


public class Main {

    public static void main(String[] args) {

        // =====================================================
        // ATIVIDADE 1 - SISTEMA DE FUNCIONARIOS
        // =====================================================
        System.out.println("\n========== ATIVIDADE 1 - FUNCIONARIOS ==========");

        Gerente gerente = new Gerente("Ana", 3000.00, 800.00);
        Vendedor vendedor = new Vendedor("Joao", 1800.00, 350.00);

        gerente.exibirDados();
        System.out.println("Salario do gerente com bonus: R$ " + gerente.calcularSalario());

        vendedor.exibirDados();
        System.out.println("Salario do vendedor com comissao: R$ " + vendedor.calcularSalario());


        // =====================================================
        // ATIVIDADE 2 - SISTEMA DE ANIMAIS
        // =====================================================
        System.out.println("\n========== ATIVIDADE 2 - ANIMAIS ==========");

        Cachorro cachorro = new Cachorro("Rex", 3, "Labrador");
        Gato gato = new Gato("Mimi", 2, "Branco");

        cachorro.exibirDados();
        cachorro.emitirSom();

        gato.exibirDados();
        gato.emitirSom();


        // =====================================================
        // ATIVIDADE 3 - SISTEMA DE VEICULOS
        // =====================================================
        System.out.println("\n========== ATIVIDADE 3 - VEICULOS ==========");

        Carro carro = new Carro("Fiat", "Argo", 2022, 4);
        Moto moto = new Moto("Honda", "CG 160", 2023, 1);

        carro.exibirInformacoes();
        carro.ligar();

        moto.exibirInformacoes();
        moto.ligar();


        // =====================================================
        // ATIVIDADE 4 - SISTEMA DE PRODUTOS
        // =====================================================
        System.out.println("\n========== ATIVIDADE 4 - PRODUTOS ==========");

        ProdutoEletronico celular = new ProdutoEletronico("Celular", 1500.00, 12);
        ProdutoEletronico notebook = new ProdutoEletronico("Notebook", 3500.00, 24);
        ProdutoAlimenticio arroz = new ProdutoAlimenticio("Arroz", 30.00, "12/2027");
        ProdutoAlimenticio feijao = new ProdutoAlimenticio("Feijao", 9.00, "08/2027");

        celular.exibirProduto();
        notebook.exibirProduto();
        arroz.exibirProduto();
        feijao.exibirProduto();


        // =====================================================
        // ATIVIDADE 5 - SISTEMA BANCARIO
        // =====================================================
        System.out.println("\n========== ATIVIDADE 5 - SISTEMA BANCARIO ==========");

        ContaCorrente contaCorrente = new ContaCorrente("Maria", 500.00, 5.00);
        ContaPoupanca contaPoupanca = new ContaPoupanca("Pedro", 300.00, 0.02);

        System.out.println("Conta corrente:");
        contaCorrente.depositar(100.00);
        contaCorrente.sacar(50.00);
        contaCorrente.exibirSaldo();

        System.out.println("Conta poupanca:");
        contaPoupanca.depositar(50.00);
        contaPoupanca.sacar(20.00);
        contaPoupanca.exibirSaldo();


        // =====================================================
        // ATIVIDADE 6 - FORMAS GEOMETRICAS
        // =====================================================
        System.out.println("\n========== ATIVIDADE 6 - FORMAS GEOMETRICAS ==========");

        Circulo circulo = new Circulo(5.0);
        Retangulo retangulo = new Retangulo(4.0, 6.0);

        circulo.exibirResultado();
        retangulo.exibirResultado();


        // =====================================================
        // ATIVIDADE 7 - SISTEMA DE BIBLIOTECA
        // =====================================================
        System.out.println("\n========== ATIVIDADE 7 - BIBLIOTECA ==========");

        Livro livro1 = new Livro("Dom Casmurro", 1899, "Machado de Assis");
        Livro livro2 = new Livro("O Pequeno Principe", 1943, "Antoine de Saint-Exupery");
        Revista revista1 = new Revista("Revista de Ciencia", 2024, 15);
        Revista revista2 = new Revista("Revista de Tecnologia", 2025, 8);

        livro1.exibirInformacoes();
        System.out.println("Autor: " + livro1.getAutor());
        System.out.println("Prazo de emprestimo: " + livro1.calcularPrazoEmprestimo() + " dias\n");

        livro2.exibirInformacoes();
        System.out.println("Autor: " + livro2.getAutor());
        System.out.println("Prazo de emprestimo: " + livro2.calcularPrazoEmprestimo() + " dias\n");

        revista1.exibirInformacoes();
        System.out.println("Edicao: " + revista1.getEdicao());
        System.out.println("Prazo de emprestimo: " + revista1.calcularPrazoEmprestimo() + " dias\n");

        revista2.exibirInformacoes();
        System.out.println("Edicao: " + revista2.getEdicao());
        System.out.println("Prazo de emprestimo: " + revista2.calcularPrazoEmprestimo() + " dias");


        // =====================================================
        // ATIVIDADE 8 - SISTEMA DE PAGAMENTOS
        // =====================================================
        System.out.println("\n========== ATIVIDADE 8 - PAGAMENTOS ==========");

        PagamentoPix pagamentoPix = new PagamentoPix(120.00, "chave@email.com");
        PagamentoCartao pagamentoCartao = new PagamentoCartao(300.00, 3);

        pagamentoPix.pagamento();
        pagamentoPix.comprovante();

        pagamentoCartao.pagamento();
        pagamentoCartao.comprovante();


        // =====================================================
        // ATIVIDADE 9 - DISPOSITIVOS ELETRONICOS
        // =====================================================
        System.out.println("\n========== ATIVIDADE 9 - DISPOSITIVOS ==========");

        Televisao televisao = new Televisao("Samsung", 5);
        Computador computador = new Computador("Dell", "Windows 11");

        televisao.ligar();
        televisao.exibirEstado();
        televisao.desligar();
        televisao.exibirEstado();

        computador.ligar();
        computador.exibirEstado();
        computador.desligar();
        computador.exibirEstado();


        // =====================================================
        // ATIVIDADE 10 - SISTEMA DE TRANSPORTE
        // =====================================================
        System.out.println("\n========== ATIVIDADE 10 - TRANSPORTE ==========");

        Onibus onibus1 = new Onibus("Urbano", 40, 4.50);
        Onibus onibus2 = new Onibus("Executivo", 30, 6.00);
        Bicicleta bicicleta1 = new Bicicleta("Mountain bike", 1, "Mountain bike");
        Bicicleta bicicleta2 = new Bicicleta("Urbana", 1, "Urbana");

        onibus1.exibirInformacoes();
        onibus1.mover();

        onibus2.exibirInformacoes();
        onibus2.mover();

        bicicleta1.exibirInformacoes();
        bicicleta1.mover();

        bicicleta2.exibirInformacoes();
        bicicleta2.mover();
    }
}


// =========================================================
// ATIVIDADE 1 - CLASSES FUNCIONARIO, GERENTE E VENDEDOR
// =========================================================

class Funcionario {
    private String nome;
    private double salario;

    public Funcionario(String nome, double salario) {
        this.nome = nome;
        this.salario = salario;
    }

    public String getNome() {
        return nome;
    }

    public double getSalario() {
        return salario;
    }

    // Retorna o salario normal do funcionario.
    public double calcularSalario() {
        return salario;
    }

    public void exibirDados() {
        System.out.println("Funcionario: " + nome);
        System.out.println("Salario base: R$ " + salario);
    }
}

class Gerente extends Funcionario {
    private double bonus;

    public Gerente(String nome, double salario, double bonus) {
        super(nome, salario); // super envia nome e salario para a classe Funcionario.
        this.bonus = bonus;
    }

    @Override
    public double calcularSalario() {
        return getSalario() + bonus;
    }
}

class Vendedor extends Funcionario {
    private double comissao;

    public Vendedor(String nome, double salario, double comissao) {
        super(nome, salario);
        this.comissao = comissao;
    }

    @Override
    public double calcularSalario() {
        return getSalario() + comissao;
    }
}


// =========================================================
// ATIVIDADE 2 - CLASSES ANIMAL, CACHORRO E GATO
// =========================================================

class Animal {
    private String nome;
    private int idade;

    public Animal(String nome, int idade) {
        this.nome = nome;
        this.idade = idade;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public void emitirSom() {
        System.out.println("Som de animal");
    }

    public void exibirDados() {
        System.out.println("Nome: " + nome);
        System.out.println("Idade: " + idade);
    }
}

class Cachorro extends Animal {
    private String raca;

    public Cachorro(String nome, int idade, String raca) {
        super(nome, idade);
        this.raca = raca;
    }

    @Override
    public void emitirSom() {
        System.out.println("Au au!");
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Raca: " + raca);
    }
}

class Gato extends Animal {
    private String cor;

    public Gato(String nome, int idade, String cor) {
        super(nome, idade);
        this.cor = cor;
    }

    @Override
    public void emitirSom() {
        System.out.println("Miau!");
    }

    @Override
    public void exibirDados() {
        super.exibirDados();
        System.out.println("Cor: " + cor);
    }
}


// =========================================================
// ATIVIDADE 3 - CLASSES VEICULO, CARRO E MOTO
// =========================================================

class Veiculo {
    private String marca;
    private String modelo;
    private int ano;

    public Veiculo(String marca, String modelo, int ano) {
        this.marca = marca;
        this.modelo = modelo;
        this.ano = ano;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public int getAno() {
        return ano;
    }

    public void ligar() {
        System.out.println("Veiculo ligado!");
    }

    public void exibirInformacoes() {
        System.out.println("Marca: " + marca);
        System.out.println("Modelo: " + modelo);
        System.out.println("Ano: " + ano);
    }
}

class Carro extends Veiculo {
    private int numeroPortas;

    public Carro(String marca, String modelo, int ano, int numeroPortas) {
        super(marca, modelo, ano);
        this.numeroPortas = numeroPortas;
    }

    @Override
    public void ligar() {
        System.out.println("Carro ligado!");
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Numero de portas: " + numeroPortas);
    }
}

class Moto extends Veiculo {
    private int cilindros;

    public Moto(String marca, String modelo, int ano, int cilindros) {
        super(marca, modelo, ano);
        this.cilindros = cilindros;
    }

    @Override
    public void ligar() {
        System.out.println("Moto ligada!");
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Cilindros: " + cilindros);
    }
}


// =========================================================
// ATIVIDADE 4 - CLASSES PRODUTO E SUAS SUBCLASSES
// =========================================================

class Produto {
    private String nome;
    private double preco;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }

    // O metodo retorna o valor em reais do desconto.
    public double calcularDesconto() {
        return 0;
    }

    public void exibirProduto() {
        double desconto = calcularDesconto();
        double precoFinal = preco - desconto;

        System.out.println("Produto: " + nome);
        System.out.println("Preco original: R$ " + preco);
        System.out.println("Desconto: R$ " + desconto);
        System.out.println("Preco final: R$ " + precoFinal);
        System.out.println();
    }
}

class ProdutoEletronico extends Produto {
    private int garantiaMeses;

    public ProdutoEletronico(String nome, double preco, int garantiaMeses) {
        super(nome, preco);
        this.garantiaMeses = garantiaMeses;
    }

    @Override
    public double calcularDesconto() {
        return getPreco() * 0.10; // 10% de desconto.
    }
}

class ProdutoAlimenticio extends Produto {
    // O enunciado parece ter um erro neste atributo ("Valor de dados").
    // Aqui foi interpretado como data de validade do alimento.
    private String dataValidade;

    public ProdutoAlimenticio(String nome, double preco, String dataValidade) {
        super(nome, preco);
        this.dataValidade = dataValidade;
    }

    @Override
    public double calcularDesconto() {
        return getPreco() * 0.05; // 5% de desconto.
    }
}


// =========================================================
// ATIVIDADE 5 - CLASSES CONTA BANCARIA E SUBCLASSES
// =========================================================

class ContaBancaria {
    private String titular;
    private double saldo;

    public ContaBancaria(String titular, double saldo) {
        this.titular = titular;
        this.saldo = saldo;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    // Este metodo protegido permite que as subclasses atualizem o saldo.
    protected void atualizarSaldo(double novoSaldo) {
        saldo = novoSaldo;
    }

    public void depositar(double valor) {
        if (valor > 0) {
            saldo = saldo + valor;
            System.out.println("Deposito realizado: R$ " + valor);
        } else {
            System.out.println("O deposito deve ser maior que zero.");
        }
    }

    public void sacar(double valor) {
        if (valor > 0 && valor <= saldo) {
            saldo = saldo - valor;
            System.out.println("Saque realizado: R$ " + valor);
        } else {
            System.out.println("Saque invalido ou saldo insuficiente.");
        }
    }

    public void exibirSaldo() {
        System.out.println("Titular: " + titular);
        System.out.println("Saldo atual: R$ " + saldo);
    }
}

class ContaCorrente extends ContaBancaria {
    private double taxaSaque;

    public ContaCorrente(String titular, double saldo, double taxaSaque) {
        super(titular, saldo);
        this.taxaSaque = taxaSaque;
    }

    @Override
    public void sacar(double valor) {
        // Na conta corrente, o saldo precisa cobrir o saque e a taxa.
        if (valor > 0 && getSaldo() >= valor + taxaSaque) {
            atualizarSaldo(getSaldo() - valor - taxaSaque);
            System.out.println("Saque realizado: R$ " + valor);
            System.out.println("Taxa do saque: R$ " + taxaSaque);
        } else {
            System.out.println("Saque invalido ou saldo insuficiente para pagar a taxa.");
        }
    }
}

class ContaPoupanca extends ContaBancaria {
    private double taxaRendimento;

    public ContaPoupanca(String titular, double saldo, double taxaRendimento) {
        super(titular, saldo);
        this.taxaRendimento = taxaRendimento;
    }

    @Override
    public void sacar(double valor) {
        // Na poupanca, o saque nao tem cobranca de taxa.
        if (valor > 0 && valor <= getSaldo()) {
            atualizarSaldo(getSaldo() - valor);
            System.out.println("Saque realizado sem taxa: R$ " + valor);
        } else {
            System.out.println("Saque invalido ou saldo insuficiente.");
        }
    }
}


// =========================================================
// ATIVIDADE 6 - FORMA GEOMETRICA, CIRCULO E RETANGULO
// =========================================================

abstract class FormaGeometrica {
    // Toda forma filha precisa criar sua propria formula de area.
    public abstract double calcularArea();

    public void exibirResultado() {
        System.out.println("Area: " + calcularArea());
    }
}

class Circulo extends FormaGeometrica {
    private double raio;

    public Circulo(double raio) {
        this.raio = raio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * raio * raio;
    }
}

class Retangulo extends FormaGeometrica {
    private double base;
    private double altura;

    public Retangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return base * altura;
    }
}


// =========================================================
// ATIVIDADE 7 - MATERIAL DE BIBLIOTECA, LIVRO E REVISTA
// =========================================================

class MaterialBiblioteca {
    private String titulo;
    private int anoPublicacao;

    public MaterialBiblioteca(String titulo, int anoPublicacao) {
        this.titulo = titulo;
        this.anoPublicacao = anoPublicacao;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getAnoPublicacao() {
        return anoPublicacao;
    }

    public void exibirInformacoes() {
        System.out.println("Titulo: " + titulo);
        System.out.println("Ano de publicacao: " + anoPublicacao);
    }

    public int calcularPrazoEmprestimo() {
        return 0;
    }
}

class Livro extends MaterialBiblioteca {
    private String autor;

    public Livro(String titulo, int anoPublicacao, String autor) {
        super(titulo, anoPublicacao);
        this.autor = autor;
    }

    public String getAutor() {
        return autor;
    }

    @Override
    public int calcularPrazoEmprestimo() {
        return 14;
    }
}

class Revista extends MaterialBiblioteca {
    private int edicao;

    public Revista(String titulo, int anoPublicacao, int edicao) {
        super(titulo, anoPublicacao);
        this.edicao = edicao;
    }

    public int getEdicao() {
        return edicao;
    }

    @Override
    public int calcularPrazoEmprestimo() {
        return 7;
    }
}


// =========================================================
// ATIVIDADE 8 - PAGAMENTO, PIX E CARTAO
// =========================================================

class Pagamento {
    private double valor;

    public Pagamento(double valor) {
        this.valor = valor;
    }

    public double getValor() {
        return valor;
    }

    public void pagamento() {
        System.out.println("Pagamento realizado.");
    }

    public void comprovante() {
        System.out.println("Valor: R$ " + valor);
    }
}

class PagamentoPix extends Pagamento {
    private String chavePix;

    public PagamentoPix(double valor, String chavePix) {
        super(valor);
        this.chavePix = chavePix;
    }

    @Override
    public void pagamento() {
        System.out.println("Pagamento via Pix realizado");
    }

    @Override
    public void comprovante() {
        System.out.println("Comprovante PIX");
        System.out.println("Chave Pix: " + chavePix);
        super.comprovante();
    }
}

class PagamentoCartao extends Pagamento {
    private int numeroParcelas;

    public PagamentoCartao(double valor, int numeroParcelas) {
        super(valor);
        this.numeroParcelas = numeroParcelas;
    }

    @Override
    public void pagamento() {
        System.out.println("Pagamento via cartao realizado");
    }

    @Override
    public void comprovante() {
        System.out.println("Comprovante do cartao");
        System.out.println("Numero de parcelas: " + numeroParcelas);
        super.comprovante();
    }
}


// =========================================================
// ATIVIDADE 9 - DISPOSITIVO, TELEVISAO E COMPUTADOR
// =========================================================

class Dispositivo {
    private String marca;
    private boolean ligado;

    public Dispositivo(String marca) {
        this.marca = marca;
        this.ligado = false; // Todo dispositivo comeca desligado.
    }

    public String getMarca() {
        return marca;
    }

    public boolean isLigado() {
        return ligado;
    }

    protected void setLigado(boolean ligado) {
        this.ligado = ligado;
    }

    public void ligar() {
        ligado = true;
        System.out.println("Dispositivo ligado.");
    }

    public void desligar() {
        ligado = false;
        System.out.println("Dispositivo desligado.");
    }

    public void exibirEstado() {
        System.out.println("Marca: " + marca);
        if (ligado) {
            System.out.println("Estado: ligado");
        } else {
            System.out.println("Estado: desligado");
        }
    }
}

class Televisao extends Dispositivo {
    private int canal;

    public Televisao(String marca, int canal) {
        super(marca);
        this.canal = canal;
    }

    @Override
    public void ligar() {
        setLigado(true);
        System.out.println("Televisao ligada no canal informado");
        System.out.println("Canal: " + canal);
    }
}

class Computador extends Dispositivo {
    private String sistemaOperacional;

    public Computador(String marca, String sistemaOperacional) {
        super(marca);
        this.sistemaOperacional = sistemaOperacional;
    }

    @Override
    public void ligar() {
        setLigado(true);
        System.out.println("Computador iniciando o sistema operacional");
        System.out.println("Sistema: " + sistemaOperacional);
    }
}


// =========================================================
// ATIVIDADE 10 - TRANSPORTE, ONIBUS E BICICLETA
// =========================================================

class Transporte {
    private String modelo;
    private int capacidadePassageiros;

    public Transporte(String modelo, int capacidadePassageiros) {
        this.modelo = modelo;
        this.capacidadePassageiros = capacidadePassageiros;
    }

    public String getModelo() {
        return modelo;
    }

    public int getCapacidadePassageiros() {
        return capacidadePassageiros;
    }

    public void mover() {
        System.out.println("Transporte em movimento.");
    }

    public void exibirInformacoes() {
        System.out.println("Modelo: " + modelo);
        System.out.println("Capacidade de passageiros: " + capacidadePassageiros);
    }
}

class Onibus extends Transporte {
    private double tarifa;

    public Onibus(String modelo, int capacidadePassageiros, double tarifa) {
        super(modelo, capacidadePassageiros);
        this.tarifa = tarifa;
    }

    @Override
    public void mover() {
        System.out.println("Onibus transportando passageiros");
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Tarifa: R$ " + tarifa);
    }
}

class Bicicleta extends Transporte {
    private String tipo;

    public Bicicleta(String modelo, int capacidadePassageiros, String tipo) {
        super(modelo, capacidadePassageiros);
        this.tipo = tipo;
    }

    @Override
    public void mover() {
        System.out.println("Bicicleta em movimento");
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Tipo: " + tipo);
    }
}
