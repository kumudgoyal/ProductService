package dev.kumud.productservice.controllers;

import dev.kumud.productservice.dtos.CreateProductRequestDto;
import dev.kumud.productservice.models.Product;
import dev.kumud.productservice.services.ProductService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
/* at the end of the day
api=method in my controller
 */
    public ProductService ProductService;

    public ProductController(ProductService ProductService){
        this.ProductService=ProductService;
    }
    @GetMapping("/Products")
    public List<Product> getAllProducts(){
        return ProductService.getAllProducts();
    }

    @GetMapping("/Products/{id}")
    public Product getSingleProduct(@PathVariable("id") long id){
        return ProductService.getSingleProduct(id);
    }

    @PostMapping("/Products")
    public Product createProduct(@RequestBody CreateProductRequestDto createProductRequestDto){
        return ProductService.createProduct(createProductRequestDto);
    }
}
