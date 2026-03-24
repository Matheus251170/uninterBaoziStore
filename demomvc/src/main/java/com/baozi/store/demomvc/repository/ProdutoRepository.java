package com.baozi.store.demomvc.repository;

import com.baozi.store.demomvc.model.Produto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {
}
