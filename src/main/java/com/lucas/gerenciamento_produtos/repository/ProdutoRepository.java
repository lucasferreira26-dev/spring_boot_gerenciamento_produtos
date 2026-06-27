package com.lucas.gerenciamento_produtos.repository;

import com.lucas.gerenciamento_produtos.entity.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
