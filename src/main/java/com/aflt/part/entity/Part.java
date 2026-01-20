package com.aflt.part.entity;

import com.aflt.project.entity.PickSlip;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "parts", schema = "project")
@Getter
@Setter
@ToString(exclude = {"pickSlips"})
public class Part {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "part_id")
    private Long id;

    @Column(name = "primary_part_no", nullable = false, length = 50, unique = true)
    private String primaryPartNumber;

    @Column(columnDefinition = "TEXT")
    private String description;

    @Column(name = "measure_unit", nullable = false, length = 20)
    private String measureUnit;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @OneToMany(mappedBy = "part")
    private List<PickSlip> pickSlips = new ArrayList<>();


    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Part pickSlip = (Part) o;
        return id != null && Objects.equals(id, pickSlip.id);
    }

    @Override
    public int hashCode() {
        return getClass().hashCode();
    }
}
