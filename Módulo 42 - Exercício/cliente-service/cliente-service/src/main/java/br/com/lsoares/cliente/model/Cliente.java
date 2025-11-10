package br.com.lsoares.cliente.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data // Gera getters, setters, toString, equals e hashCode
@AllArgsConstructor // Gera construtor com todos os argumentos
@NoArgsConstructor // Gera construtor sem argumentos
@Document(collection = "clientes") // Define esta classe como um documento MongoDB
public class Cliente {

    @Id // Marca o campo como ID do documento
    private String id;
    private String nome;
    private String email;
    private String cpf; // Um campo simples para exemplificar

}
