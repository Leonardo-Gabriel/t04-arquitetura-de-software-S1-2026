package com.fag.lucasmartins.arquitetura_software.service;

import com.fag.lucasmartins.arquitetura_software.dto.ProdutoRequestDTO;
import com.fag.lucasmartins.arquitetura_software.dto.ProdutoResponseDTO;
import com.fag.lucasmartins.arquitetura_software.model.Produto;
import com.fag.lucasmartins.arquitetura_software.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

@Service
public class ProdutoServiceImpl implements ProdutoService {

    private final ProdutoRepository repository;

    // Injeção de dependência via construtor (recomendado pelo SOLID)
    public ProdutoServiceImpl(ProdutoRepository repository) {
        this.repository = repository;
    }

    @Override
    public ProdutoResponseDTO cadastrarProduto(ProdutoRequestDTO dto) {
        // 1. Instancia o Modelo de Domínio
        Produto produto = new Produto(dto.getNome(), dto.getPreco(), dto.getEstoque());

        // 2. Aplica as regras de negócio
        produto.validarProdutoPremium();
        produto.calcularPrecoFinal();

        // 3. Persiste os dados isolando o banco de dados
        repository.salvar(produto);

        // 4. Retorna o DTO de resposta
        return new ProdutoResponseDTO(
                produto.getNome(),
                produto.getPreco(),
                produto.getPrecoFinal(),
                produto.getEstoque(),
                "Produto cadastrado com sucesso!"
        );
    }
}