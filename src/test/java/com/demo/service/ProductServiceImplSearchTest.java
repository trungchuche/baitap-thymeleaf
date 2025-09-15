package com.demo.service;

import com.demo.model.Product;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

class ProductServiceImplSearchTest {
    private ProductServiceImpl productService;

    @BeforeEach
    void setUp() {
        productService = new ProductServiceImpl();
        // Thêm dữ liệu mẫu nếu cần
        productService.createProduct(new Product(100L, "iPhone 15 Pro Max", 30000));
        productService.createProduct(new Product(101L, "Samsung Galaxy S24 Ultra", 35000));
        productService.createProduct(new Product(102L, "MacBook Air", 25000));
        productService.createProduct(new Product(103L, "Dell Inspiron", 18000));
    }

    @Test
    void testSearchByFullName() {
        List<Product> result = productService.searchProducts("iPhone 15 Pro Max");
        Assertions.assertEquals(1, result.size(), "Kết quả phải có đúng 1 sản phẩm");
        Assertions.assertEquals("iPhone 15 Pro Max", result.get(0).getName(), "Tên sản phẩm phải là 'iPhone 15 Pro Max'");
    }

    @Test
    void testSearchByPartialName() {
        List<Product> result = productService.searchProducts("MacBook");
        Assertions.assertTrue(result.size() > 0, "Phải tìm thấy ít nhất 1 sản phẩm chứa từ 'MacBook'");
        Assertions.assertTrue(result.stream().anyMatch(p -> p.getName().contains("MacBook")), "Kết quả phải chứa sản phẩm có tên chứa 'MacBook'");
    }

    @Test
    void testSearchCaseInsensitive() {
        List<Product> result = productService.searchProducts("samsung");
        Assertions.assertTrue(result.size() > 0, "Phải tìm thấy sản phẩm có tên chứa 'samsung' (không phân biệt hoa thường)");
        Assertions.assertTrue(result.get(0).getName().toLowerCase().contains("samsung"), "Tên sản phẩm phải chứa 'samsung'");
    }

    @Test
    void testSearchNotFound() {
        List<Product> result = productService.searchProducts("Không tồn tại");
        Assertions.assertEquals(0, result.size(), "Không được trả về sản phẩm nào nếu từ khoá không tồn tại");
    }
}
