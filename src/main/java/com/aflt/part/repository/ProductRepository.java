package com.aflt.part.repository;

import com.aflt.part.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Query("SELECT DISTINCT p FROM Product p JOIN p.parts part WHERE part.primaryPartNumber IN :partNumbers")
    List<Product> findByPartsPrimaryPartNumberIn(@Param("partNumbers") List<String> partNumbers);

    @Query("SELECT p FROM Product p LEFT JOIN FETCH p.parts WHERE p.id = :id")
    Optional<Product> findByIdWithParts(@Param("id") Long id);

    List<Product> findByNameContainingIgnoreCase(String name);

    // Метод для поиска продуктов по названию списка
    @Query("SELECT p FROM Product p WHERE :listName MEMBER OF p.lists")
    List<Product> findByListName(@Param("listName") String listName);

    // Метод для поиска продуктов, созданных после определенной даты
    List<Product> findByCreatedAtAfter(Date date);

    // Метод для подсчета продуктов
    long count();
}