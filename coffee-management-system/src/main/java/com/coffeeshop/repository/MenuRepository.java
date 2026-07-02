package com.coffeeshop.repository;

import com.coffeeshop.entity.MenuItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MenuRepository extends JpaRepository<MenuItem, Long> {
    List<MenuItem> findByIsAvailableTrue();
    List<MenuItem> findByCategory(MenuItem.Category category);
    List<MenuItem> findByCategoryAndIsAvailableTrue(MenuItem.Category category);
    
    @Query("SELECT m FROM MenuItem m WHERE m.isAvailable = true ORDER BY m.category, m.name")
    List<MenuItem> findAllAvailableMenuItems();
}

