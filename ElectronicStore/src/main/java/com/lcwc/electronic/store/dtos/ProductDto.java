package com.lcwc.electronic.store.dtos;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@ToString
public class ProductDto {

    private String productId;
    private String title;
    private String description;
    private String price;
    private String discountedPrice;
    private String quantity;
    private String addedDate;
    private boolean live;
    private boolean stock;
    private String productImageName;


}
