// ProductInput.java
package com.example.demo.model;
import lombok.Data;

@Data
public class ProductInput {
    private String productName;
    private int quantity;
    private double unitPrice;
    private String images;
    private String description;
    private double discount;
    private short status = 1;
    private Integer categoryId;
}