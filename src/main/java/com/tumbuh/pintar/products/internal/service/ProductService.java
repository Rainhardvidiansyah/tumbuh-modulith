package com.tumbuh.pintar.products.internal.service;

import com.tumbuh.pintar.products.internal.repository.ProductRepository;

import com.tumbuh.pintar.user.api.UserPublicApi;
import org.springframework.stereotype.Service;


@Service
public class ProductService {

    private final ProductRepository productRepository;

//    private final UserPublicApi api;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
        //this.api = api;
    }


    void save(){
        productRepository.saveProduct("", 22.0, 3, "");
    }
}
