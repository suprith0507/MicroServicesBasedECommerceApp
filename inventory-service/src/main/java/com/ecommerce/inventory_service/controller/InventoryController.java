package com.ecommerce.inventory_service.controller;

import com.ecommerce.inventory_service.dto.ProductDTO;
import com.ecommerce.inventory_service.service.InventoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class InventoryController {

    private final InventoryService inventoryService;


    @GetMapping("/getAllProducts")
    public ResponseEntity<List<ProductDTO>> getAll(){
        var productsList =inventoryService.findAll();
        return ResponseEntity.ok().body(productsList);

    }
    @GetMapping("/{productId}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Integer productId){
        var productDTO =inventoryService.findById(productId);
        return ResponseEntity.ok().body(productDTO);
    }

}
