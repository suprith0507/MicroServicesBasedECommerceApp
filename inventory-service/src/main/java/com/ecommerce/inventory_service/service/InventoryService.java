package com.ecommerce.inventory_service.service;

import com.ecommerce.inventory_service.dto.ProductDTO;
import com.ecommerce.inventory_service.entity.Product;
import com.ecommerce.inventory_service.repository.ProductRespository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class InventoryService {

    private final ProductRespository productRespository;
    private final ModelMapper modelMapper;

    public ProductDTO findById(int id) {

        Optional<Product> product =productRespository.findById(id);
        if(product.isPresent()){
            return product.stream().map(a->modelMapper.map(a,ProductDTO.class)).findFirst().get();
        }
        throw new RuntimeException("Product not found");
    }

    public List<ProductDTO> findAll() {
            List<Product> productList= productRespository.findAll();

        List<ProductDTO> productDTOList= productList.stream().
                map(a->modelMapper.map(a,ProductDTO.class)).collect(Collectors.toList());

        return productDTOList;
    }
}
