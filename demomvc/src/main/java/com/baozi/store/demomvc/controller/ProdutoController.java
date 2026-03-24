package com.baozi.store.demomvc.controller;

import com.baozi.store.demomvc.model.Produto;
import com.baozi.store.demomvc.repository.ProdutoRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {
    private final ProdutoRepository produtoRepository;

    public ProdutoController(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;
    }

    @PostMapping("/criar")
    public Produto criar(@RequestBody Produto produto) {
        return produtoRepository.save(produto);
    }

    @GetMapping("/consultar/{id}")
    public Produto consultarPorId(@PathVariable Long id) {
        Optional<Produto> produto = produtoRepository.findById(id);
        return produto.orElse(null);
    }

    @GetMapping("/listar")
    public List<Produto> listarTodos() {
        return produtoRepository.findAll();
    }

    @DeleteMapping("/deletar/{id}")
    public void apagar(@PathVariable Long id) {
        produtoRepository.deleteById(id);
    }

    @PutMapping("/atualizar/{id}")
    public Produto atualizar(@PathVariable Long id, @RequestBody Produto produto) {
        produto.setId(id);
        return produtoRepository.save(produto);
    }
}
