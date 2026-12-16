package atividade08_pagamentos;

public class Main {
    public static void main(String[] args) {
        PagamentoPix pix = new PagamentoPix(150.00, "joao@email.com");
        PagamentoCartao cartao = new PagamentoCartao(1200.00, 6);

        pix.processarPagamento();
        pix.exibirComprovante();

        System.out.println();
        cartao.processarPagamento();
        cartao.exibirComprovante();
    }
}
