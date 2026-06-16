package com.example.servico_auditor_dlq.infrastructure.adapters.out.persistence.repository;

import org.springframework.stereotype.Repository;

import com.example.servico_auditor_dlq.application.ports.out.PedidoErrorRepositoryPort;
import com.example.servico_auditor_dlq.core.domain.bo.PedidoErrorBO;
import com.example.servico_auditor_dlq.infrastructure.adapters.out.persistence.entity.PedidoErrorEntity;
import com.example.servico_auditor_dlq.infrastructure.adapters.out.persistence.jpa.PedidoErrorJpaRepository;
import com.example.servico_auditor_dlq.infrastructure.adapters.out.persistence.mapper.PedidoErrorMapper;
import com.fasterxml.jackson.core.JsonProcessingException;


@Repository
public class PedidoErrorRepository implements PedidoErrorRepositoryPort {
    
    private final PedidoErrorJpaRepository pedidoErrorJpaRepository;

    public PedidoErrorRepository(PedidoErrorJpaRepository pedidoErrorJpaRepository) {
        this.pedidoErrorJpaRepository = pedidoErrorJpaRepository;
    }

    @Override
    public PedidoErrorBO salvar(PedidoErrorBO pedidoErrorBO) throws JsonProcessingException {
        PedidoErrorEntity pedidoErrorEntity = PedidoErrorMapper.toEntity(pedidoErrorBO);
        pedidoErrorJpaRepository.save(pedidoErrorEntity);
        return pedidoErrorBO;
    }

}
