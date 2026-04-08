package com.gbr.prova_eliel.Services;

import com.gbr.prova_eliel.Entitys.ProdutoEntity;
import com.gbr.prova_eliel.Repositorys.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    ProdutoRepository produtoRepository;

    public ProdutoEntity salvar(ProdutoEntity produtoEntity) {
        return produtoRepository.save(produtoEntity);
    }

    public List<ProdutoEntity> listartodos() {
        return produtoRepository.findAll();
    }

    public ProdutoEntity buscarPorid(Long id) {
        return produtoRepository.findById(id).orElse(null);
    }

    public void deletarPorId(Long id) {
        produtoRepository.deleteById(id);
    }

    public ProdutoEntity atualizarProduto(Long id, ProdutoEntity produtoEntity) {
       ProdutoEntity newproduto = produtoRepository.findById(id).orElse(null);

       newproduto.setNome(produtoEntity.getNome());
       newproduto.setDescricao(produtoEntity.getDescricao());
       newproduto.setPreco(produtoEntity.getPreco());
       newproduto.setStatus_produto(produtoEntity.getStatus_produto());

       return produtoRepository.save(newproduto);
    }
}
