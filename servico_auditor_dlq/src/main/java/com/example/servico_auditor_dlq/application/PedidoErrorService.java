package com.example.servico_auditor_dlq.application;

import org.springframework.stereotype.Service;

import com.example.servico_auditor_dlq.application.ports.in.PedidoErrorServicePort;
import com.example.servico_auditor_dlq.application.ports.out.PedidoErrorRepositoryPort;
import com.example.servico_auditor_dlq.core.domain.bo.PedidoErrorBO;
import com.fasterxml.jackson.core.JsonProcessingException;

@Service
public class PedidoErrorService implements PedidoErrorServicePort {

  private final PedidoErrorRepositoryPort pedidoErrorRepository;

  public PedidoErrorService(PedidoErrorRepositoryPort pedidoErrorRepository) {
    this.pedidoErrorRepository = pedidoErrorRepository;
  }

  @Override
  public PedidoErrorBO processarPedido(
      PedidoErrorBO pedidoErrorBO) throws JsonProcessingException {

    pedidoErrorRepository.salvar(pedidoErrorBO);

    return pedidoErrorBO;
  }
}