package br.com.lsoares.produto.controller;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import br.com.lsoares.produto.model.Produto;
import br.com.lsoares.produto.repository.IProdutoRepository;

import java.util.List;

@RestController
@RequestMapping("/api/produtos") // Endpoint base
public class ProdutoController {

    @Autowired
    private IProdutoRepository repository;

    // Funcionalidade: CADASTRAR (POST)
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Produto cadastrar(@RequestBody Produto produto) {
        return repository.save(produto);
    }

    // Funcionalidade: PESQUISAR TUDO (GET)
    @GetMapping
    public List<Produto> pesquisarTodos() {
        return repository.findAll();
    }

    // Funcionalidade: PESQUISAR POR ID (GET)
    @GetMapping("/{id}")
    public ResponseEntity<Produto> pesquisarPorId(@PathVariable String id) {
        return repository.findById(id)
                .map(produto -> ResponseEntity.ok(produto))
                .orElse(ResponseEntity.notFound().build());
    }

    // Funcionalidade: ALTERAR (PUT)
    @PutMapping("/{id}")
    public ResponseEntity<Produto> alterar(@PathVariable String id, @RequestBody Produto produtoDetalhes) {
        return repository.findById(id)
                .map(produtoExistente -> {
                    produtoExistente.setNome(produtoDetalhes.getNome());
                    produtoExistente.setDescricao(produtoDetalhes.getDescricao());
                    produtoExistente.setPreco(produtoDetalhes.getPreco());
                    Produto produtoAtualizado = repository.save(produtoExistente);
                    return ResponseEntity.ok(produtoAtualizado);
                })
                .orElse(ResponseEntity.notFound().build());
    }
}
