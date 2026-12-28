package com.ecommerce.order_service.clients;

import com.ecommerce.order_service.dto.ProductResponseDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@FeignClient(name="inventory-service",path="/products/core" ,url = "http://inventory-service:9010")
public interface ProductsOpenFeignClient {

    @GetMapping("/getAllProducts")
    public List<ProductResponseDTO> getAllProducts();
}
