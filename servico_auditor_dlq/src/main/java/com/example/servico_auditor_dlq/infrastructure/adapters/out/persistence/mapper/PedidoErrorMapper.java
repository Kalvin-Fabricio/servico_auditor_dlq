package com.example.servico_auditor_dlq.infrastructure.adapters.out.persistence.mapper;

import java.time.Instant;
import java.util.UUID;

import com.example.servico_auditor_dlq.core.domain.bo.PedidoErrorBO;
import com.example.servico_auditor_dlq.infrastructure.adapters.out.persistence.entity.PedidoErrorEntity;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class PedidoErrorMapper {

    private static ObjectMapper objectMapper = new ObjectMapper().findAndRegisterModules();;

    public PedidoErrorMapper(ObjectMapper objectMapper) {
        PedidoErrorMapper.objectMapper = objectMapper;
    }

    public static PedidoErrorEntity toEntity(PedidoErrorBO pedidoErrorBO) throws JsonProcessingException {

      

        PedidoErrorEntity pedidoErrorEntity = new PedidoErrorEntity();
        pedidoErrorEntity.setId(UUID.randomUUID());
        pedidoErrorEntity.setQueueName(pedidoErrorBO.getOrigin());
        pedidoErrorEntity.setPayload(objectMapper.writeValueAsString(pedidoErrorBO));
        pedidoErrorEntity.setTimestamp(Instant.now().toString());
        pedidoErrorEntity.setStatus("PENDING");
        pedidoErrorEntity.setSeverity(pedidoErrorBO.definirSeveridade());

        return pedidoErrorEntity;
    }

  public static PedidoErrorBO toBO(PedidoErrorEntity entity) throws JsonProcessingException {

    
    return objectMapper.readValue(entity.getPayload(), PedidoErrorBO.class);
    
  }



}
