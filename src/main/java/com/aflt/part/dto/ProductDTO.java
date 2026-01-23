package com.aflt.part.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Getter
@Setter
public class ProductDTO {
    private Long id;
    private String name;
    private String description;
    private List<PartDTO> parts = new ArrayList<>();
    private List<String> lists = new ArrayList<>();
    private Date createdAt;
    private Date updatedAt;

    // Конструктор для конвертации из Entity
    public ProductDTO(com.aflt.part.entity.Product product) {
        this.id = product.getId();
        this.name = product.getName();
        this.description = product.getDescription();
        this.createdAt = product.getCreatedAt();
        this.updatedAt = product.getUpdatedAt();

        if (product.getParts() != null) {
            product.getParts().forEach(part ->
                    this.parts.add(new PartDTO(part)));
        }

        if (product.getLists() != null) {
            this.lists = new ArrayList<>(product.getLists());
        }
    }
}

@Getter
@Setter
class PartDTO {
    private Long id;
    private String primaryPartNumber;
    private String description;
    private String measureUnit;

    public PartDTO(com.aflt.part.entity.Part part) {
        this.id = part.getId();
        this.primaryPartNumber = part.getPrimaryPartNumber();
        this.description = part.getDescription();
        this.measureUnit = part.getMeasureUnit();
    }
}
