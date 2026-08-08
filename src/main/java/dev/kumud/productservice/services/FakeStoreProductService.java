package dev.kumud.productservice.services;

import dev.kumud.productservice.dtos.CreateProductRequestDto;
import dev.kumud.productservice.dtos.FakeStoreProductDto;
import dev.kumud.productservice.exceptions.ProductNotFoundException;
import dev.kumud.productservice.models.Product;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class FakeStoreProductService implements ProductService{

    private RestTemplate restTemplate; //using this you will be able to call the external api

    public FakeStoreProductService(RestTemplate restTemplate){
        this.restTemplate=restTemplate;
    }
    @Override
    public List<Product> getAllProducts() {
        FakeStoreProductDto[] fakeStoreProductDtos= restTemplate.getForObject("https://fakestoreapi.com/products/",
                FakeStoreProductDto[].class);
        List<Product> products=new ArrayList<>();

        for(FakeStoreProductDto fakeStoreProductDto:fakeStoreProductDtos){
            Product p=fakeStoreProductDto.toProduct();
            products.add(p);
        }
        return products;
    }

    @Override
    public Product getSingleProduct(long id) throws ProductNotFoundException {
        /* call the external fakestoreProduct api*/
        /*FakeStoreProductDto fakeStoreProductDto= restTemplate.getForObject("https://fakestoreapi.com/products/"+id,
                FakeStoreProductDto.class);*/
        ResponseEntity<FakeStoreProductDto> fakeStoreProductDtoResponseEntity = restTemplate.getForEntity("https://fakestoreapi.com/products/"+id,
                FakeStoreProductDto.class);
        //        if(fakeStoreProductDtoResponseEntity.getStatusCode() != HttpStatusCode.valueOf(200)){
//                  //handle this exception
//                }
        //       fakeStoreProductDtoResponseEntity.getHeaders();

       FakeStoreProductDto fakeStoreProductDto = fakeStoreProductDtoResponseEntity.getBody();
        if(fakeStoreProductDto == null){
            throw new ProductNotFoundException("Product with id " + id + " is not present with the service. It's an invalid id");
      }
        return fakeStoreProductDto.toProduct();
    }

    @Override
    public Product createProduct(String title, String description,
                                 int price,String image_url,String category) {
        FakeStoreProductDto fakeStoreProductDto=new FakeStoreProductDto();
        fakeStoreProductDto.setTitle(title);
        // fakeStoreProductDto.setCategory(category);
        fakeStoreProductDto.setPrice(price);
        fakeStoreProductDto.setDescription(description);
        fakeStoreProductDto.setImage(image_url);

        FakeStoreProductDto fakeStoreProductDto1= restTemplate.postForObject("https://fakestoreapi.com/products/",
                fakeStoreProductDto, FakeStoreProductDto.class);
        return fakeStoreProductDto1.toProduct();
    }
}