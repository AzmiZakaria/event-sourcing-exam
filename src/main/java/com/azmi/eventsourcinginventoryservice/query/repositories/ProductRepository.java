package com.azmi.eventsourcinginventoryservice.query.repositories;

import com.azmi.eventsourcinginventoryservice.model.ProductState;
import com.azmi.eventsourcinginventoryservice.query.entities.ProductEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<ProductEntity, String> {
    List<ProductEntity> findByState(ProductState state);
    List<ProductEntity> findByCategoryId(String categoryId);
}
