package br.com.lsoares.produto.repository;


import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import br.com.lsoares.produto.model.Produto;

@Repository
public interface IProdutoRepository extends MongoRepository<Produto, String> {
    // Podemos adicionar consultas personalizadas aqui se necessário
}