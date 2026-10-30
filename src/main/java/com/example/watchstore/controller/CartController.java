package com.example.watchstore.controller;

import com.example.watchstore.model.Product;
import com.example.watchstore.repository.ProductRepository;
import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.*;

@Controller
@RequestMapping("/cart")
public class CartController {

    private final ProductRepository productRepository;

    public CartController(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @SuppressWarnings("unchecked")
    private Map<Long, Integer> getCart(HttpSession session) {
        Map<Long, Integer> cart = (Map<Long, Integer>) session.getAttribute("cart");
        if (cart == null) {
            cart = new LinkedHashMap<>();
            session.setAttribute("cart", cart);
        }
        return cart;
    }

    @PostMapping("/add/{id}")
    public String add(@PathVariable Long id,
                      @RequestParam(defaultValue = "1") int qty,
                      HttpSession session) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Product not found"));
        if (!p.isActive() || p.getStock() <= 0) return "redirect:/products";

        Map<Long, Integer> cart = getCart(session);
        int current = cart.getOrDefault(id, 0);
        cart.put(id, Math.min(current + Math.max(qty, 1), p.getStock()));
        return "redirect:/cart";
    }

    @PostMapping("/update/{id}")
    public String update(@PathVariable Long id,
                         @RequestParam int qty,
                         HttpSession session) {
        Map<Long, Integer> cart = getCart(session);
        productRepository.findById(id).ifPresent(p -> {
            if (qty <= 0) cart.remove(id);
            else cart.put(id, Math.min(qty, p.getStock()));
        });
        return "redirect:/cart";
    }

    @GetMapping("/remove/{id}")
    public String remove(@PathVariable Long id, HttpSession session) {
        getCart(session).remove(id);
        return "redirect:/cart";
    }

    @GetMapping
    public String cart(HttpSession session, Model model) {
        Map<Long, Integer> cart = getCart(session);
        List<CartItem> items = new ArrayList<>();
        BigDecimal total = BigDecimal.ZERO;

        for (Map.Entry<Long, Integer> entry : cart.entrySet()) {
            productRepository.findById(entry.getKey()).ifPresent(p -> {
                if (p.isActive()) {
                    items.add(new CartItem(p, entry.getValue()));
                }
            });
        }
        for (CartItem item : items) {
            total = total.add(item.subtotal());
        }

        model.addAttribute("items", items);
        model.addAttribute("total", total);
        return "cart";
    }

    public record CartItem(Product product, int quantity) {
        public BigDecimal subtotal() {
            return product.getPrice().multiply(BigDecimal.valueOf(quantity));
        }
    }
}
