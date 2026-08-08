package dev.kumud.productservice.services;
import dev.kumud.productservice.dtos.CreateProductRequestDto;
import dev.kumud.productservice.exceptions.ProductNotFoundException;
import dev.kumud.productservice.models.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();

    Product getSingleProduct(long id) throws ProductNotFoundException;

    Product createProduct(String title, String description,
                          int price,String image,String category);
}
