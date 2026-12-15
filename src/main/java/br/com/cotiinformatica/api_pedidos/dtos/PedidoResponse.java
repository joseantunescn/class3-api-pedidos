package br.com.cotiinformatica.api_pedidos.dtos;

import java.time.LocalDateTime;

public record PedidoResponse(

        String id,
        String solicitante,
        String emailSolicitante,
        String descricao,
        LocalDateTime dataHora,
        String status

) {
}
