package com.coffeeshop.repository;

import com.coffeeshop.entity.CoffeeTable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface TableRepository extends JpaRepository<CoffeeTable, Long> {
    Optional<CoffeeTable> findByTableNumber(String tableNumber);
    List<CoffeeTable> findByStatus(CoffeeTable.TableStatus status);
    List<CoffeeTable> findByCapacityGreaterThanEqual(Integer capacity);
    
    @Query("SELECT t FROM CoffeeTable t WHERE t.status = 'AVAILABLE' AND t.capacity >= :minCapacity ORDER BY t.capacity")
    List<CoffeeTable> findAvailableTablesWithCapacity(Integer minCapacity);
}

