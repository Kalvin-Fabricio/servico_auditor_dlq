package com.example.servico_auditor_dlq.infrastructure.adapters.in.messaging.DLQ.mapper;



import com.example.servico_auditor_dlq.core.domain.bo.OrderItemBO;
import com.example.servico_auditor_dlq.core.domain.bo.PedidoErrorBO;
import com.example.servico_auditor_dlq.infrastructure.adapters.in.messaging.DLQ.dto.OrderItemDTO;
import com.example.servico_auditor_dlq.infrastructure.adapters.in.messaging.DLQ.dto.PedidoDTO;


public class PedidoMapper {

    public static PedidoErrorBO toBO(PedidoDTO dto) {

        PedidoErrorBO bo = new PedidoErrorBO();

        bo.setZipCode(dto.getZipCode());
        bo.setCustomerId(dto.getCustomerId());
        bo.setOrigin(dto.getOrigin());
        bo.setOccurredAt(dto.getOccurredAt());

        bo.setOrderItems(
            dto.getOrderItems()
                .stream()
                .map(PedidoMapper::toOrderItemBO)
                .toList()
        );

        return bo;
    }

    private static OrderItemBO toOrderItemBO(OrderItemDTO dto) {

        OrderItemBO bo = new OrderItemBO();

        bo.setSku(dto.getSku());
        bo.setAmount(dto.getAmount());

        return bo;
    }
}