package com.demo.service;

import com.demo.model.Product;
import com.demo.service.ProductServiceImpl;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

// Test chức năng sửa sản phẩm (edit)
class ProductServiceImplEditTest {
    private ProductServiceImpl productService;
    private Product sanPhamMau;

    // Khởi tạo dữ liệu trước mỗi test
    @BeforeEach
    void setUp() {
        productService = new ProductServiceImpl();
        sanPhamMau = new Product(1L, "Sản phẩm A", 100000.0);
        productService.createProduct(sanPhamMau);
    }

    // Dọn dẹp sau mỗi test
    @AfterEach
    void tearDown() {
        productService.deleteProduct(1L);
    }

    // Test sửa thông tin sản phẩm thành công
    @Test
    void testEditProductSuccess() {
        // Sửa tên và giá sản phẩm
        Product sanPhamSua = new Product(1L, "Sản phẩm A đã sửa", 150000.0);
        productService.updateProduct(sanPhamSua);
        Product ketQua = productService.getProductById(1L);
        assertNotNull(ketQua, "Sản phẩm phải tồn tại sau khi sửa");
        assertEquals("Sản phẩm A đã sửa", ketQua.getName(), "Tên sản phẩm phải được cập nhật");
        assertEquals(150000.0, ketQua.getPrice(), "Giá sản phẩm phải được cập nhật");
    }

    // Test sửa sản phẩm không tồn tại
    @Test
    void testEditProductNotFound() {
        Product sanPhamKhongTonTai = new Product(99L, "Không tồn tại", 0.0);
        productService.updateProduct(sanPhamKhongTonTai);
        Product ketQua = productService.getProductById(99L);
        assertNull(ketQua, "Sản phẩm không tồn tại thì không được sửa");
    }
}
