package com.example.watchstore.controller;

import com.example.watchstore.model.ContactMessage;
import com.example.watchstore.model.Product;
import com.example.watchstore.repository.ContactMessageRepository;
import com.example.watchstore.repository.ProductRepository;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
public class HomeController {

    private final ProductRepository productRepository;
    private final ContactMessageRepository contactMessageRepository;

    public HomeController(ProductRepository productRepository,
                          ContactMessageRepository contactMessageRepository) {
        this.productRepository = productRepository;
        this.contactMessageRepository = contactMessageRepository;
    }

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("featuredProducts",
                productRepository.findTop8ByFeaturedTrueAndActiveTrueOrderByIdDesc());
        return "index";
    }

    @GetMapping("/products")
    public String products(@RequestParam(required = false) String category,
                           @RequestParam(required = false) String brand,
                           @RequestParam(required = false) String q,
                           Model model) {
        if (q != null && !q.isBlank()) {
            model.addAttribute("products",
                    productRepository.findByNameContainingIgnoreCaseOrBrandContainingIgnoreCaseAndActiveTrueOrderByIdDesc(q, q));
        } else if (category != null && !category.isBlank()) {
            model.addAttribute("products", productRepository.findByCategoryIgnoreCaseAndActiveTrueOrderByIdDesc(category));
        } else if (brand != null && !brand.isBlank()) {
            model.addAttribute("products", productRepository.findByBrandIgnoreCaseAndActiveTrueOrderByIdDesc(brand));
        } else {
            model.addAttribute("products", productRepository.findByActiveTrueOrderByIdDesc());
        }
        model.addAttribute("selectedCategory", category);
        model.addAttribute("selectedBrand", brand);
        model.addAttribute("search", q);
        return "products";
    }

    @GetMapping("/products/{id}")
    public String productDetails(@PathVariable Long id, Model model) {
        Product product = productRepository.findById(id)
                .filter(Product::isActive)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
        model.addAttribute("product", product);
        return "product-details";
    }

    @GetMapping("/about")
    public String about() {
        return "about";
    }

    @GetMapping("/contact")
    public String contact(Model model) {
        model.addAttribute("contactMessage", new ContactMessage());
        return "contact";
    }

    @PostMapping("/contact")
    public String submitContact(@Valid @ModelAttribute("contactMessage") ContactMessage contactMessage,
                                BindingResult result) {
        if (result.hasErrors()) {
            return "contact";
        }
        contactMessageRepository.save(contactMessage);
        return "redirect:/contact?success";
    }
}
