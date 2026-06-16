package com.example.servico_auditor_dlq.infrastructure.adapters.in.messaging.DLQ.listener;


import org.springframework.stereotype.Component;

import com.example.servico_auditor_dlq.application.ports.in.PedidoErrorServicePort;
import com.example.servico_auditor_dlq.core.domain.bo.PedidoErrorBO;
import com.example.servico_auditor_dlq.infrastructure.adapters.in.messaging.DLQ.dto.PedidoDTO;
import com.example.servico_auditor_dlq.infrastructure.adapters.in.messaging.DLQ.mapper.PedidoMapper;
import com.fasterxml.jackson.core.JsonProcessingException;

import io.awspring.cloud.sqs.annotation.SqsListener;

@Component
public class DlqConsumerListener {

    private final PedidoErrorServicePort pedidoErrorService;

  public DlqConsumerListener(PedidoErrorServicePort pedidoErrorService) {
    this.pedidoErrorService = pedidoErrorService;
  }

    @SqsListener("${queue.order-events}")
    public void receberMensagem(PedidoDTO pedidoDTO) throws JsonProcessingException  {
        System.out.println("Mensagem recebida");

        PedidoErrorBO pedidoErrorBO = PedidoMapper.toBO(pedidoDTO);

        pedidoErrorService.processarPedido(pedidoErrorBO);
    }

}
