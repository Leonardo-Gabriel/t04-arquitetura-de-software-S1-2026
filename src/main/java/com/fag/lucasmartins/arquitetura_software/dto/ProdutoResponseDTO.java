package com.fag.lucasmartins.arquitetura_software.dto;

public class ProdutoResponseDTO {
    private String nome;
    private double preco;
    private double precoFinal;
    private int estoque;
    private String mensagem;

    public ProdutoResponseDTO(String nome, double preco, double precoFinal, int estoque, String mensagem) {
        this.nome = nome;
        this.preco = preco;
        this.precoFinal = precoFinal;
        this.estoque = estoque;
        this.mensagem = mensagem;
    }

    // Getters
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public double getPrecoFinal() { return precoFinal; }
    public int getEstoque() { return estoque; }
    public String getMensagem() { return mensagem; }
}