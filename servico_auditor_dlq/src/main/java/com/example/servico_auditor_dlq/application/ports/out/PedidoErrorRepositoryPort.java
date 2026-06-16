package com.example.servico_auditor_dlq.application.ports.out;

import com.example.servico_auditor_dlq.core.domain.bo.PedidoErrorBO;
import com.fasterxml.jackson.core.JsonProcessingException;

public interface PedidoErrorRepositoryPort {
    
    PedidoErrorBO salvar(PedidoErrorBO pedidoErrorBO) throws JsonProcessingException;

}
