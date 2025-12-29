package com.azmi.eventsourcinginventoryservice.query.repositories;

import com.azmi.eventsourcinginventoryservice.query.entities.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CategoryRepository extends JpaRepository<CategoryEntity, String> {
}
