package com.example.product_manager.service;

import com.example.product_manager.exception.ProductNotFoundException;
import com.example.product_manager.model.Product;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class ProductService {

    // Dữ liệu giả lập (lưu trong RAM)
    private final List<Product> products = new ArrayList<>();
    // AtomicLong dùng để sinh ID tự tăng an toàn trong môi trường đa luồng
    private final AtomicLong idCounter = new AtomicLong();

    @Autowired
    public ProductService() {
        // Dùng constructor đầy đủ (do @AllArgsConstructor sinh ra)
        products.add(new Product(idCounter.getAndIncrement(), "Laptop Dell XPS", 15000000));
        products.add(new Product(idCounter.getAndIncrement(), "iPhone 15 Pro Max", 28000000));
        products.add(new Product(idCounter.getAndIncrement(), "Tai nghe Sony WH-1000XM5", 8000000));    }


    // Lấy tất cả sản phẩm
    public List<Product> getAllProduct() {
        return new ArrayList<>(products);
    }

    // Tìm sản phẩm theo ID
    public Product getProductById(Long id) {
        return products.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    // Thêm sản phẩm mới
    public Product addProduct(Product product) {
        // Kiểm tra dữ liệu đầu vào
        if (product.getName() == null || product.getName().isBlank()) {
            throw new IllegalArgumentException("Tên sản phẩm không được để trống!");
        }
        if (product.getPrice() <= 0) {
            throw new IllegalArgumentException("Giá sản phẩm phải lớn hơn 0!");
        }
        Long newId = idCounter.getAndIncrement();
        product.setId(newId);
        products.add(product);
        return product;
    }

    // Cập nhật sản phẩm theo ID
    public Product updateProduct(Long id, Product updateProduct) {
        // Tìm sản phẩm cần cập nhật
        Product existing = getProductById(id);
        if (updateProduct.getName() == null || updateProduct.getName().isBlank()) {
            throw new IllegalArgumentException("Tên sản phẩm không được để trống!");
        }
        if (updateProduct.getPrice() <= 0) {
            throw new IllegalArgumentException("Giá sản phẩm phải lớn hơn 0!");
        }

        // cập nhật thông tin và giữ nguyên ID
        existing.setName(updateProduct.getName());
        existing.setPrice(updateProduct.getPrice());
        return existing;
    }

    // Xóa sản phẩm theo ID
    public void deleteProduct(Long id) {
        // Kiểm tra sản phẩm tồn tại
        getProductById(id);

        products.removeIf(p -> p.getId().equals(id));
    }
}
