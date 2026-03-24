package com.baozi.store.demomvc.repository;

import com.baozi.store.demomvc.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {
}
