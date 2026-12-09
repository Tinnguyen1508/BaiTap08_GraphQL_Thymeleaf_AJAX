// CategoryInput.java
package com.example.demo.model;
import lombok.Data;

@Data
public class CategoryInput {
    private String name;
    private String images;
    private Integer status = 1;
}