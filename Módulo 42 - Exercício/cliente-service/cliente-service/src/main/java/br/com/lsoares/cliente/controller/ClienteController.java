package br.com.lsoares.cliente.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.com.lsoares.cliente.model.Cliente;
import br.com.lsoares.cliente.repository.IClienteRepository;

import java.util.List;

@RestController
@RequestMapping("/api/clientes") // Endpoint base
public class ClienteController {

    @Autowired
    private IClienteRepository repository;

    // Funcionalidade: CADASTRAR (POST)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Cliente cadastrar(@RequestBody Cliente cliente) {
        return repository.save(cliente);
    }

    // Funcionalidade: PESQUISAR TUDO (GET)
    @GetMapping
    public List<Cliente> pesquisarTodos() {
        return repository.findAll();
    }

    // Funcionalidade: PESQUISAR POR ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<Cliente> pesquisarPorId(@PathVariable String id) {
        return repository.findById(id)
                .map(cliente -> ResponseEntity.ok(cliente))
                .orElse(ResponseEntity.notFound().build());
    }

    // Funcionalidade: ALTERAR (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Cliente> alterar(@PathVariable String id, @RequestBody Cliente clienteDetalhes) {
        return repository.findById(id)
                .map(clienteExistente -> {
                    clienteExistente.setNome(clienteDetalhes.getNome());
                    clienteExistente.setEmail(clienteDetalhes.getEmail());
                    clienteExistente.setCpf(clienteDetalhes.getCpf());
                    Cliente clienteAtualizado = repository.save(clienteExistente);
                    return ResponseEntity.ok(clienteAtualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
