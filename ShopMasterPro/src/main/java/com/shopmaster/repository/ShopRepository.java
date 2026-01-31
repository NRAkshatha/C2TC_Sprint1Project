package com.shopmaster.repository;

import com.shopmaster.entity.Shop;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface ShopRepository extends JpaRepository<Shop, Integer> {
    
    Optional<Shop> findByName(String name);
    Optional<Shop> findByEmail(String email);
    boolean existsByName(String name);
    boolean existsByEmail(String email);
}