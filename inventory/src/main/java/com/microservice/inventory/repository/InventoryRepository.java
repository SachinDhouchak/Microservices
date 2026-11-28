package com.microservice.inventory.repository;

import com.microservice.inventory.entity.Inventory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.NativeQuery;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

@Repository
public interface InventoryRepository extends JpaRepository<Inventory, Long> {


    @Modifying
    @Transactional
    @Query( value = """
            UPDATE product
             SET quantity_available = quantity_available - :quantity
             WHERE product_id = :productId;
            """ , nativeQuery = true   )
    public Integer reservedStock(@Param("productId") Long productId, @Param("quantity") Integer quantity);


    @Modifying
    @Transactional
    @Query( value = """
            UPDATE product
             SET quantity_available = quantity_available + :quantity
             WHERE product_id = :productId;
            """ , nativeQuery = true   )
    public Integer restoreStock(@Param("productId") Long productId, @Param("quantity") Integer quantity);
}