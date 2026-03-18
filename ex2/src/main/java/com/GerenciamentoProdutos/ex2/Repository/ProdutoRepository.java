package com.GerenciamentoProdutos.ex2.Repository;

import com.GerenciamentoProdutos.ex2.Model.ProdutoModel;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<ProdutoModel, Long> {
}
