package com.example.servico_auditor_dlq.application.ports.in;

import com.example.servico_auditor_dlq.core.domain.bo.PedidoErrorBO;
import com.fasterxml.jackson.core.JsonProcessingException;

public interface PedidoErrorServicePort {
    
    PedidoErrorBO processarPedido(PedidoErrorBO pedidoErrorBO) throws JsonProcessingException;

}
