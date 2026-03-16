package com.fag.lucasmartins.arquitetura_software.model;

public class Produto {
    private String nome;
    private double preco;
    private double precoFinal;
    private int estoque;

    public Produto(String nome, double preco, int estoque) {
        this.nome = nome;
        this.preco = preco;
        this.estoque = estoque;
        this.precoFinal = preco; // Inicia igual ao preço base
    }

    // Comportamentos de Domínio Ricos
    public void validarProdutoPremium() {
        if (this.nome != null && this.nome.toLowerCase().contains("premium")) {
            if (this.preco < 100.0) {
                throw new IllegalArgumentException("Erro: Produtos Premium não podem custar menos de R$ 100,00.");
            }
        }
    }

    public void calcularPrecoFinal() {
        if (this.estoque >= 50) {
            this.precoFinal = this.preco - (this.preco * 0.10); // Desconto de 10%
        } else {
            this.precoFinal = this.preco;
        }
    }

    // Getters
    public String getNome() { return nome; }
    public double getPreco() { return preco; }
    public double getPrecoFinal() { return precoFinal; }
    public int getEstoque() { return estoque; }
}