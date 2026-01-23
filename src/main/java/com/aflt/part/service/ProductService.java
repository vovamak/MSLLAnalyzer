package com.aflt.part.service;

import com.aflt.part.dto.ProductDTO;
import com.aflt.part.entity.Part;
import com.aflt.part.entity.Product;
import com.aflt.part.exception.ResourceNotFoundException;
import com.aflt.part.repository.ProductRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional(readOnly = true)
public class ProductService {

    @Autowired
    private ProductRepository productRepository;

    public Product findById(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }
    public ProductDTO findByIdAsDTO(Long id) {
        Product product = findById(id);
        return new ProductDTO(product);
    }
    public List<ProductDTO> findProductsByPartNumbersAsDTO(List<String> partNumbers) {
        List<Product> products = findProductsByPartNumbers(partNumbers);
        return products.stream()
                .map(ProductDTO::new)
                .collect(Collectors.toList());
    }

    @Transactional
    public Product save(Product product) {
        return productRepository.save(product);
    }

    @Transactional
    public void deleteById(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException("Product not found with id: " + id);
        }
        productRepository.deleteById(id);
    }

    public List<Product> findAll() {
        return productRepository.findAll();
    }

    public List<Product> findProductsByPartNumbers(List<String> partNumbers) {
        return productRepository.findByPartsPrimaryPartNumberIn(partNumbers);
    }

    // Метод для получения продукта с его частями
    public Product findByIdWithParts(Long id) {
        return productRepository.findByIdWithParts(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    // Метод для добавления части к продукту
    @Transactional
    public Product addPartToProduct(Long productId, Part part) {
        Product product = findById(productId);
        product.addPart(part);
        part.setProduct(product);
        return productRepository.save(product);
    }

    // Метод для удаления части из продукта
    @Transactional
    public Product removePartFromProduct(Long productId, Long partId) {
        Product product = findByIdWithParts(productId);
        Part partToRemove = product.getParts().stream()
                .filter(p -> p.getId().equals(partId))
                .findFirst()
                .orElseThrow(() -> new ResourceNotFoundException("Part not found with id: " + partId + " in product: " + productId));

        product.removePart(partToRemove);
        partToRemove.setProduct(null);
        return productRepository.save(product);
    }

    // Проверка существования продукта
    public boolean existsById(Long id) {
        return productRepository.existsById(id);
    }

    // Поиск по имени продукта
    public List<Product> findByNameContaining(String name) {
        return productRepository.findByNameContainingIgnoreCase(name);
    }
}