package br.com.lsoares.cliente.repository;


import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;
import br.com.lsoares.cliente.model.Cliente;

@Repository
public interface IClienteRepository extends MongoRepository<Cliente, String> {
    // Spring Data MongoDB já fornece métodos para:
    // save(), findAll(), findById(), deleteById(), etc.
    // Para pesquisar por outros campos:
    Cliente findByCpf(String cpf);
}