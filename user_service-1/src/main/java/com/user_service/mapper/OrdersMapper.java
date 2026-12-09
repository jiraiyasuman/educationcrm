package com.user_service.mapper;

import org.mapstruct.Mapper;

import com.user_service.dto.OrdersDto;
import com.user_service.entity.Orders;

@Mapper(componentModel = "cdi")
public interface OrdersMapper {

	public Orders mapTOrders(OrdersDto ordersDto);
	public OrdersDto mapToOrdersDto(Orders orders);
}
