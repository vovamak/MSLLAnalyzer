package com.aflt.part.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Table(name = "products")
@Getter
@Setter
@NoArgsConstructor

public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(name = "name", nullable = false)
    private String name;
    @Column(name = "description", columnDefinition = "TEXT")
    private String description;
    @OneToMany(cascade = CascadeType.ALL, orphanRemoval = true)
    @JoinColumn(name = "product_id")
    private List<Part> parts = new ArrayList<>();

    @ElementCollection
    @CollectionTable(name = "product_lists", joinColumns = @JoinColumn(name = "product_id"))
    @Column(name = "list_name")
    private List<String> lists = new ArrayList<>();

    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "created_at")
    private Date createdAt = new Date();
    @Temporal(TemporalType.TIMESTAMP)
    @Column(name = "updated_at")
    private Date updatedAt = new Date();
    public Product(String name, String description) {
        this.name = name;
        this.description = description;
    }
    public void addPart(Part part) {
        parts.add(part);
    }
    public void removePart(Part part) {
        parts.remove(part);
    }
    @PreRemove
    private void preRemove() {
        // Перед удалением продукта обнуляем ссылки у всех его деталей
        for (Part part : parts) {
            part.setProduct(null);
        }
        parts.clear();
    }

}
