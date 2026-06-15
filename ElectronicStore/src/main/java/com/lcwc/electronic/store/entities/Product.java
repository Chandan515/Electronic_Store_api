package com.lcwc.electronic.store.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table(name = "products")
public class Product {

    @Id
    private String productId;
    private String title;

    @Column(length = 1000)
    private String description;
    private String price;
    private String discountedPrice;
    private String quantity;
    private Date addedDate;
    private boolean live;
    private boolean stock;
    private String productImageName;


}
