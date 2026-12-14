package com.ecommerce.order_service.dto;

import com.ecommerce.order_service.entity.OrderItem;
import jakarta.persistence.CascadeType;
import jakarta.persistence.FetchType;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.List;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderDTO {

    private Long orderId;

    private LocalDateTime orderDate;

    private Double totalAmount;

    private String orderStatus;

    private List<OrderItemDTO> orderItemList;
}
