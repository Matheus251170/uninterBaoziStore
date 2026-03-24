package com.baozi.store.demomvc.repository;

import com.baozi.store.demomvc.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepository extends JpaRepository<Pedido, Long> {
}
