package dev.kumud.productservice.dtos;

import dev.kumud.productservice.models.Category;
import dev.kumud.productservice.models.Product;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FakeStoreProductDto {
    private String title;
    private String description;
    private String image;
    private String category;
    private int price;

    public Product toProduct(){
        Product product = new Product();
        product.setTitles(title);
        product.setPrice(price);
        product.setDescription(description);

        Category category1 = new Category();
        category1.setTitle(category);

        //product.setCategory(category1);
        product.setImage_url(image);

        return product;
    }
}