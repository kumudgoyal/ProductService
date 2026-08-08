package dev.kumud.productservice.controllers;

import dev.kumud.productservice.dtos.CreateProductRequestDto;
import dev.kumud.productservice.dtos.ErrorDTO;
import dev.kumud.productservice.exceptions.ProductNotFoundException;
import dev.kumud.productservice.models.Product;
import dev.kumud.productservice.services.ProductService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class ProductController {
    /* at the end of the day
    api=method in my controller
     */
    public ProductService ProductService;

    public ProductController(ProductService ProductService) {
        this.ProductService = ProductService;
    }

    @GetMapping("/Products")
    public List<Product> getAllProducts() {
        return ProductService.getAllProducts();
    }

    @GetMapping("/Products/{id}")
    public ResponseEntity<Product> getSingleProduct(@PathVariable("id") long id) throws ProductNotFoundException {
        Product p = ProductService.getSingleProduct(id);
        ResponseEntity<Product> responseEntity;
        if (p == null) {
            responseEntity = new ResponseEntity<>(p, HttpStatus.NOT_FOUND);
        } else {
            responseEntity = new ResponseEntity<>(p, HttpStatus.OK);
        }

        return responseEntity;
    }

    @PostMapping("/Products")
    public Product createProduct(@RequestBody CreateProductRequestDto createProductRequestDto) {
        return ProductService.createProduct(createProductRequestDto.getTitle(),
                createProductRequestDto.getDescription(),
                (int) createProductRequestDto.getPrice(),
                createProductRequestDto.getImage(),
                createProductRequestDto.getCategory());
    }

//    @ExceptionHandler(ProductNotFoundException.class)
//    public ResponseEntity<ErrorDTO> handleProductNotFoundException(ProductNotFoundException productNotFoundException) {
//        ErrorDTO errorDTO = new ErrorDTO();
//
//        errorDTO.setMessage(productNotFoundException.getMessage());
//
//        ResponseEntity<ErrorDTO> responseEntity = new ResponseEntity<>(errorDTO, HttpStatus.NOT_FOUND);
//
//        return responseEntity;
//    }
}
