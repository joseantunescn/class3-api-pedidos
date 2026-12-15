package br.com.cotiinformatica.api_pedidos.dtos;

public record PedidoRequest(
        String solicitante,
        String emailSolicitante,
        String descricao
) {



}
