package dev.kumud.productservice.services;
import dev.kumud.productservice.dtos.CreateProductRequestDto;
import dev.kumud.productservice.models.Product;

import java.util.List;

public interface ProductService {
    List<Product> getAllProducts();
    Product getSingleProduct(long id);
    Product createProduct(CreateProductRequestDto createProductRequestDto);
}
