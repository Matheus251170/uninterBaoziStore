package com.baozi.store.demomvc.controller;


import com.baozi.store.demomvc.model.Cliente;
import com.baozi.store.demomvc.repository.ClienteRepository;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    private final ClienteRepository clienteRepository;

    public ClienteController(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    @PostMapping("/criar")
    public Cliente criar(@RequestBody Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    @GetMapping("/consultar/{id}")
    public Cliente consultarPorId(@PathVariable Long id) {
        Optional<Cliente> cliente = clienteRepository.findById(id);
        return cliente.orElse(null);
    }

    @GetMapping("/listar")
    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    @DeleteMapping("/deletar/{id}")
    public void apagar(@PathVariable Long id) {
        clienteRepository.deleteById(id);
    }

    @PutMapping("/atualizar/{id}")
    public Cliente atualizar(@PathVariable Long id, @RequestBody Cliente cliente) {
        cliente.setId(id);
        return clienteRepository.save(cliente);
    }
}
