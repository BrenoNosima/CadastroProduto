package com.bn.cadastroproduto.services;

import com.bn.cadastroproduto.models.ProdutoModel;
import com.bn.cadastroproduto.repositories.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public ProdutoModel criarProduto(ProdutoModel produtoModel) {
        return produtoRepository.save(produtoModel);
    }

    public List<ProdutoModel> listarProdutos() {
        return produtoRepository.findAll();
    }

    public void deletarPorduto(Long id) {
        produtoRepository.deleteById(id);
    }

    public ProdutoModel atualizarproduto(Long id, ProdutoModel pordutoModel) {
        ProdutoModel newProdutoModel = produtoRepository.findById(id).get();
        newProdutoModel.setNome(pordutoModel.getNome());
        newProdutoModel.setPreco(pordutoModel.getPreco());
        newProdutoModel.setQuantidadeEmEstoque(pordutoModel.getQuantidadeEmEstoque());
        return produtoRepository.save(newProdutoModel);
    }
}
