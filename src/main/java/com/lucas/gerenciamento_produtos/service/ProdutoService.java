package com.lucas.gerenciamento_produtos.service;

import com.lucas.gerenciamento_produtos.entity.Produto;
import com.lucas.gerenciamento_produtos.repository.ProdutoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;

    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    public Produto cadastrar(Produto produto){
        return produtoRepository.save(produto);
    }

    public List<Produto> listarProdutos(){
        return produtoRepository.findAll();
    }

    public Optional<Produto> buscarPorId(Long id){
        return produtoRepository.findById(id);
    }

    public void deletar(Long id){
        produtoRepository.deleteById(id);
    }

    public Produto atualizar(Long id, Produto novoProduto){
        Produto produto = produtoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        produto.setNome(novoProduto.getNome());
        produto.setValor(novoProduto.getValor());
        produto.setQuantidade(novoProduto.getQuantidade());

        return produtoRepository.save(produto);
    }
}
