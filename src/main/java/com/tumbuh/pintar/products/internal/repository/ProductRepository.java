package com.tumbuh.pintar.products.internal.repository;

public interface ProductRepository {

    void saveProduct(String productName, Double price, int Stock, String description);
}
