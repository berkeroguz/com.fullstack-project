package com.berker.ecommerce;

import com.berker.ecommerce.model.Category;
import com.berker.ecommerce.model.Product;
import com.berker.ecommerce.repository.CategoryRepository;
import com.berker.ecommerce.repository.ProductRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataLoader implements CommandLineRunner {

    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public DataLoader(ProductRepository productRepository, CategoryRepository categoryRepository) {
        this.productRepository = productRepository;
        this.categoryRepository = categoryRepository;
    }

    @Override
    public void run(String... args) throws Exception {
        if (productRepository.count() == 0) {
            // 1. Önce Kategorileri Oluştur
            Category elektronik = new Category();
            elektronik.setName("Elektronik");
            categoryRepository.save(elektronik);

            Category giyim = new Category();
            giyim.setName("Giyim");
            categoryRepository.save(giyim);

            // 2. Ürünleri Oluştur ve Kategoriye Bağla
            Product product1 = new Product();
            product1.setName("Apple MacBook Pro M3");
            product1.setDescription("16GB RAM, 512GB SSD");
            product1.setPrice(75000.0);
            product1.setImageUrl("macbook.jpg");
            product1.setCategory(elektronik); // İlişkiyi burada kuruyoruz!

            Product product2 = new Product();
            product2.setName("Logitech MX Master 3S");
            product2.setDescription("Kablosuz Mouse");
            product2.setPrice(4500.0);
            product2.setImageUrl("mouse.jpg");
            product2.setCategory(elektronik);

            Product product3 = new Product();
            product3.setName("Mavi Jeans");
            product3.setDescription("Slim Fit Kot Pantolon");
            product3.setPrice(1200.0);
            product3.setImageUrl("jeans.jpg");
            product3.setCategory(giyim);

            productRepository.save(product1);
            productRepository.save(product2);
            productRepository.save(product3);

            System.out.println("✅ Kategorili Test verileri yüklendi!");
        }
    }
}