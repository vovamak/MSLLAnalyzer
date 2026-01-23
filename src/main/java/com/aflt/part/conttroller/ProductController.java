package com.aflt.part.conttroller;

import com.aflt.part.dto.ProductDTO;
import com.aflt.part.entity.Product;
import com.aflt.part.exception.ResourceNotFoundException;
import com.aflt.part.service.ProductService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
import java.util.stream.Collectors;

@Controller
@RequestMapping("/products")
public class ProductController {
    @Autowired
    private ProductService productService;

    @GetMapping("/search-by-parts")
    public String searchProductsByPartNumbers(
            @RequestParam(value = "partNumbers", required = false) List<String> partNumbers,
            Model model) {

        if (partNumbers != null && !partNumbers.isEmpty()) {
            partNumbers = partNumbers.stream()
                    .filter(p -> p != null && !p.trim().isEmpty())
                    .collect(Collectors.toList());

            if (!partNumbers.isEmpty()) {
                List<ProductDTO> products = productService.findProductsByPartNumbersAsDTO(partNumbers);
                model.addAttribute("products", products);
                model.addAttribute("searchedPartNumbers", partNumbers);
            }
        }

        return "product-part-search";
    }

    @GetMapping("/view/{id}")
    public String viewProduct(@PathVariable Long id, Model model) {
        try {
            ProductDTO product = productService.findByIdAsDTO(id);
            model.addAttribute("product", product);
            return "product-details";
        } catch (ResourceNotFoundException e) {
            model.addAttribute("error", e.getMessage());
            return "redirect:/products/search-by-parts";
        }
    }
}
