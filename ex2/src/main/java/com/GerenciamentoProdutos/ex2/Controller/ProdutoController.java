package com.GerenciamentoProdutos.ex2.Controller;

import com.GerenciamentoProdutos.ex2.Model.ProdutoModel;
import com.GerenciamentoProdutos.ex2.Service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ProdutoModel criar(@RequestBody ProdutoModel produtoModel) {
        return produtoService.salvar(produtoModel);
    }

    @GetMapping
    public List<ProdutoModel> findAll() {
        return produtoService.findAll();
    }

    @GetMapping("/{id}")
    public Optional<ProdutoModel> findById(@PathVariable Long id) {
        return produtoService.findById(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        produtoService.deleteById(id);
    }

}
