package com.example.watchstore.config;

import com.example.watchstore.model.Product;
import com.example.watchstore.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.math.BigDecimal;
import java.util.List;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner seedProducts(ProductRepository repo) {
        return args -> {
            if (repo.count() > 0) return;

            repo.saveAll(List.of(
                product("Chrono Classic", "Titan", "Analog", "6499.00", "7999.00",
                        "A clean everyday chronograph with a premium stainless-steel case and comfortable leather strap.",
                        "https://images.unsplash.com/photo-1524805444758-089113d48a6d?auto=format&fit=crop&w=900&q=85", 18, true),
                product("Urban Edge", "Fossil", "Chronograph", "8999.00", "10999.00",
                        "Modern chronograph styling, bold dial markers and a reliable quartz movement for everyday wear.",
                        "https://images.unsplash.com/photo-1523275335684-37898b6baf30?auto=format&fit=crop&w=900&q=85", 14, true),
                product("Executive Steel", "Casio", "Analog", "7499.00", "8999.00",
                        "Elegant steel bracelet watch designed for office, events and smart-casual outfits.",
                        "https://images.unsplash.com/photo-1539874754764-5a96559165b0?auto=format&fit=crop&w=900&q=85", 22, true),
                product("Midnight Sport", "Fastrack", "Sports", "3999.00", "4999.00",
                        "Sporty everyday watch with a strong black dial and comfortable strap.",
                        "https://images.unsplash.com/photo-1508057198894-247b23fe5ade?auto=format&fit=crop&w=900&q=85", 25, true),
                product("Heritage Brown", "Timex", "Leather", "5999.00", "6999.00",
                        "Vintage-inspired dial paired with a rich brown leather strap for a timeless look.",
                        "https://images.unsplash.com/photo-1523170335258-f5ed11844a49?auto=format&fit=crop&w=900&q=85", 16, true),
                product("Minimal Silver", "Sonata", "Minimal", "2999.00", "3499.00",
                        "Minimal dial and slim case make this an easy match with any outfit.",
                        "https://images.unsplash.com/photo-1495857000853-fe46c8aefc30?auto=format&fit=crop&w=900&q=85", 30, false),
                product("Ocean Blue", "Titan", "Diver", "9999.00", "11999.00",
                        "A bold blue dial and water-inspired styling for weekend and travel looks.",
                        "https://images.unsplash.com/photo-1508685096489-7aacd43bd3b1?auto=format&fit=crop&w=900&q=85", 11, true),
                product("Golden Luxe", "Fossil", "Luxury", "12999.00", "14999.00",
                        "Statement gold-tone finish and refined details for special occasions.",
                        "https://images.unsplash.com/photo-1547996160-81dfa63595aa?auto=format&fit=crop&w=900&q=85", 8, false)
            ));
        };
    }

    private Product product(String name, String brand, String category,
                            String price, String oldPrice, String description,
                            String image, int stock, boolean featured) {
        Product p = new Product();
        p.setName(name);
        p.setBrand(brand);
        p.setCategory(category);
        p.setPrice(new BigDecimal(price));
        p.setOldPrice(new BigDecimal(oldPrice));
        p.setDescription(description);
        p.setImageUrl(image);
        p.setStock(stock);
        p.setFeatured(featured);
        p.setActive(true);
        return p;
    }
}
