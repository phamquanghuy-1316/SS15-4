package com.hackathon.bt4;

import jakarta.transaction.Transactional;
import org.springframework.data.jdbc.repository.query.Modifying;
import org.springframework.data.jdbc.repository.query.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {

    @Modifying
    @Transactional
    @Query("UPDATE Product p SET p.price = p.price - (p.price * :discount / 100) " +
            "WHERE p.category.name = :catName AND p.status = 'ACTIVE'")
    int updatePriceByCategory(@Param("catName") String catName, @Param("discount") double discount);
}
