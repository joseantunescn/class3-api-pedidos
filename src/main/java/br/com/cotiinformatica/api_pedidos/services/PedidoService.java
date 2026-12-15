package br.com.cotiinformatica.api_pedidos.services;

import br.com.cotiinformatica.api_pedidos.dtos.PedidoRequest;
import br.com.cotiinformatica.api_pedidos.dtos.PedidoResponse;
import br.com.cotiinformatica.api_pedidos.repositories.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class PedidoService {

    @Autowired
    private PedidoRepository pedidoRepository;

    public PedidoResponse criar(PedidoRequest request) {
        //todo
        return null;
    }
}
