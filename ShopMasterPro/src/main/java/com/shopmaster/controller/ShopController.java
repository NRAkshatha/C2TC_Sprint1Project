package com.shopmaster.controller;



import com.shopmaster.dto.ShopRequestDTO;
import com.shopmaster.entity.Shop;
import com.shopmaster.service.ShopService;  // IMPORT FROM com.shopmaster.service
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/shops")
public class ShopController {
    
    @Autowired
    private ShopService shopService;  
    
   

    
    @PostMapping
    public ResponseEntity<?> createShop(@Valid @RequestBody ShopRequestDTO shopRequestDTO) {
        try {
            Shop createdShop = shopService.createShop(shopRequestDTO);
            return new ResponseEntity<>(createdShop, HttpStatus.CREATED);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @GetMapping("/{id}")
    public ResponseEntity<?> getShopById(@PathVariable Integer id) {
        try {
            Shop shop = shopService.getShopById(id);
            return ResponseEntity.ok(shop);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
    
    @GetMapping
    public ResponseEntity<List<Shop>> getAllShops() {
        List<Shop> shops = shopService.getAllShops();
        return ResponseEntity.ok(shops);
    }
    
    @GetMapping("/name/{name}")
    public ResponseEntity<?> getShopByName(@PathVariable String name) {
        try {
            Shop shop = shopService.getShopByName(name);
            return ResponseEntity.ok(shop);
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<?> updateShop(
            @PathVariable Integer id, 
            @Valid @RequestBody ShopRequestDTO shopRequestDTO) {
        try {
            Shop updatedShop = shopService.updateShop(id, shopRequestDTO);
            return ResponseEntity.ok(updatedShop);
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
    
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteShop(@PathVariable Integer id) {
        try {
            shopService.deleteShop(id);  // FIXED: Removed "ShopService."
            return ResponseEntity.noContent().build();
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
        }
    }
    
    @GetMapping("/exists/{name}")
    public ResponseEntity<Boolean> checkShopExists(@PathVariable String name) {
        boolean exists = shopService.shopExistsByName(name);  // FIXED: Use autowired service
        return ResponseEntity.ok(exists);
    }
}