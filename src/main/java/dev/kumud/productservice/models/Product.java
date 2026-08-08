package dev.kumud.productservice.models;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor

//Use of @Getter ---> Reduce the boilerplate code ..we can directly access it
//public String getDesc() {
//    return description;
//}
@Entity
public class Product extends BaseModel{
    private String titles;
    private String description;
    private int price;
    @ManyToOne(cascade = CascadeType.PERSIST)
    private Category category;
    private String image_url;
}
