package com.gbr.prova_eliel.Controllers;

import com.gbr.prova_eliel.Entitys.ProdutoEntity;
import com.gbr.prova_eliel.Services.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping (path = "/api/produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping
    public ResponseEntity<ProdutoEntity> salvarProduto(@RequestBody ProdutoEntity produto){
        ProdutoEntity newProduto = produtoService.salvar(produto);

        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequestUri()
                .path("/{id}")
                .buildAndExpand(produto.getId())
                .toUri();

        return ResponseEntity.created(uri).body(produto);
    }

    @GetMapping
    public ResponseEntity<List<ProdutoEntity>> listarProdutos(){
        return ResponseEntity.ok(produtoService.listartodos());
    }

    @GetMapping ("/{id}")
    public ResponseEntity<ProdutoEntity> buscarId(@PathVariable Long id){
        ProdutoEntity produtoEntity = produtoService.buscarPorid(id);

        if(produtoEntity == null){
            return ResponseEntity.notFound().build();
        }else {
            return ResponseEntity.ok(produtoEntity);
        }
    }

    @PutMapping ("/{id}")
    public ResponseEntity<ProdutoEntity> atualizarProduto(@RequestBody ProdutoEntity produto, @PathVariable Long id){
        if (produtoService.buscarPorid(id) == null){
            return ResponseEntity.notFound().build();
        }else{

            return ResponseEntity.ok(produtoService.atualizarProduto(id, produto));
    }

    }
    @DeleteMapping ("/{id}")
    public ResponseEntity<?> deletarProduto (@PathVariable Long id){
        if (produtoService.buscarPorid(id) == null){
            return ResponseEntity.notFound().build();
        }else{
            produtoService.deletarPorId(id);
            return ResponseEntity.ok().build();
        }
    }
}
