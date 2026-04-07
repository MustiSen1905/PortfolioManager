package com.money.portfolio_manager.repository;

import com.money.portfolio_manager.entity.CategoryEntity;
import org.springframework.data.jpa.repository.JpaRepository;


import java.util.List;
import java.util.Optional;


public interface CategoryRepository extends JpaRepository<CategoryEntity, Long> {

    List<CategoryEntity> findByProfileId(Long profileId);

    Optional<CategoryEntity> findByIdAndProfileId(Long id, Long profileID);

    List<CategoryEntity> findByTypeAndProfileId(String type, Long profileID);

    Boolean existsByNameAndProfileId(String name, Long profileId);
}
