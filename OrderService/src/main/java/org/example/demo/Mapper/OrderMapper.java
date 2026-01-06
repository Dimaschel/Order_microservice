package org.example.demo.Mapper;

import org.example.demo.Entity.Order;
import org.example.OrderEvent;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface OrderMapper {
    @Mapping(source = "id", target = "orderId")
    OrderEvent toEvent(Order order);
}