package com.hackathon.bt4;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class ProductService {
    @Autowired
    private ProductRepository productRepository;
    public String applyDiscountToCategory(String categoryName, double discountPercentage) {
        if (discountPercentage < 0 || discountPercentage > 100) {
            throw new DiscountUpdateException("Phần trăm giảm giá không hợp lệ (phải từ 0 - 100)");
        }
        int rowsAffected = productRepository.updatePriceByCategory(categoryName, discountPercentage);
        if (rowsAffected == 0) {
            throw new DiscountUpdateException("Không tìm thấy sản phẩm nào thuộc danh mục '"
                    + categoryName + "' để cập nhật");
        }
        return "Cập nhật thành công giá cho " + rowsAffected + " sản phẩm.";
    }
}
