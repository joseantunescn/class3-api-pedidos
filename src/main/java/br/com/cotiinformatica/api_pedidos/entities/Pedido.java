package br.com.cotiinformatica.api_pedidos.entities;

import br.com.cotiinformatica.api_pedidos.enums.StatusPedido;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document(collection = "pedidos")
public class Pedido {

    @Id
    private String id;
    private String solicitante;
    private String emailSolicitante;
    private String descricao;
    private LocalDateTime dataHora;
    private StatusPedido status;
}
