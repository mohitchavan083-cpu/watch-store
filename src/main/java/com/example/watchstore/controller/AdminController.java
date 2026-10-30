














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
@RequestMapping("/admin")
public class AdminController {

    private final ProductRepository productRepository;
    private final ContactMessageRepository contactMessageRepository;

    public AdminController(ProductRepository productRepository,
                           ContactMessageRepository contactMessageRepository) {
        this.productRepository = productRepository;
        this.contactMessageRepository = contactMessageRepository;
    }

    @GetMapping
    public String dashboard(Model model) {
        model.addAttribute("products", productRepository.findAll());
        model.addAttribute("messages", contactMessageRepository.findAll());
        model.addAttribute("productCount", productRepository.count());
        model.addAttribute("messageCount", contactMessageRepository.count());
        return "admin/dashboard";
    }

    @GetMapping("/products/new")
    public String newProduct(Model model) {
        Product product = new Product();
        product.setActive(true);
        model.addAttribute("product", product);
        return "admin/product-form";
    }

    @PostMapping("/products/save")
    public String saveProduct(@Valid @ModelAttribute("product") Product product,
                              BindingResult result) {
        if (result.hasErrors()) {
            return "admin/product-form";
        }
        productRepository.save(product);
        return "redirect:/admin?success";
    }

    @GetMapping("/products/edit/{id}")
    public String editProduct(@PathVariable Long id, Model model) {
        model.addAttribute("product",
                productRepository.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Product not found")));
        return "admin/product-form";
    }

    @GetMapping("/products/delete/{id}")
    public String deleteProduct(@PathVariable Long id) {
        productRepository.deleteById(id);
        return "redirect:/admin";
    }

    @GetMapping("/messages/delete/{id}")
    public String deleteMessage(@PathVariable Long id) {
        contactMessageRepository.deleteById(id);
        return "redirect:/admin";
    }
}
