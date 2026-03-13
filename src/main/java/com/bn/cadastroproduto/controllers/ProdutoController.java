package com.bn.cadastroproduto.controllers;

import com.bn.cadastroproduto.models.ProdutoModel;
import com.bn.cadastroproduto.repositories.ProdutoRepository;
import com.bn.cadastroproduto.services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ProdutoModel salvar(@RequestBody ProdutoModel produtoModel) {
        return produtoService.criarProduto(produtoModel);
    }

    @GetMapping
    public List<ProdutoModel> listarProdutos() {
        return  produtoService.listarProdutos();
    }

    @PutMapping("/{id}")
    public ProdutoModel atualizarProduto(@PathVariable Long id, @RequestBody ProdutoModel produtoModel) {
        return produtoService.atualizarproduto(id,produtoModel);
    }

    @DeleteMapping("/{id}")
    public void deletarProduto(@PathVariable Long id) {
        produtoService.deletarPorduto(id);
    }
}
