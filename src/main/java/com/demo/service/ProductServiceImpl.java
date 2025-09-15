package com.demo.service;

import com.demo.model.Product;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Service
public class ProductServiceImpl implements IProductService {
    private static final Map<Long, Product> products;

    static {
        products = new HashMap<>();
        products.put(1L, new Product(1L, "iPhone 15", 25000));
        products.put(2L, new Product(2L, "Samsung Galaxy S23", 22000));
        products.put(3L, new Product(3L, "MacBook Pro", 45000));
        products.put(4L, new Product(4L, "Dell XPS 13", 30000));
        products.put(5L, new Product(5L, "AirPods Pro", 6000));
    }


    @Override
    public List<Product> getAllProducts() {
        return new ArrayList<>(products.values());
    }

    @Override
    public Product getProductById(Long id) {
        return products.get(id);
    }

    @Override
    public void createProduct(Product product) {
        products.put(product.getId(), product);
    }

    @Override
    public void updateProduct(Product product) {
        Product existing = products.get(product.getId());
        if (existing != null) {
            existing.setName(product.getName());
            existing.setPrice(product.getPrice());
        }
    }

    @Override
    public void deleteProduct(Long id) {
        products.remove(id);
    }

    @Override
    public List<Product> searchProducts(String keyword) {
        List<Product> result = new ArrayList<>();
        for (Product product : products.values()) {
            if (product.getName().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(product);
            }
        }
        return result;
    }
}
