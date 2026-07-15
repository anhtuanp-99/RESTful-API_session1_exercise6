package com.example.product_manager.exception;

// Ngoại lệ khi không tìm thấy sản phẩm
public class ProductNotFoundException extends RuntimeException{
    public ProductNotFoundException(Long id) {
        super("Không tìm thấy sản phẩm có ID: " + id);
    }
}
