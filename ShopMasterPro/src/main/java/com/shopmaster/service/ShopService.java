package com.shopmaster.service;

import com.shopmaster.dto.ShopRequestDTO;
import com.shopmaster.entity.Shop;
import java.util.List;

public interface ShopService {
    
    Shop createShop(ShopRequestDTO shopRequestDTO);
    Shop getShopById(Integer id);
    Shop getShopByName(String name);
    List<Shop> getAllShops();
    Shop updateShop(Integer id, ShopRequestDTO shopRequestDTO);
    void deleteShop(Integer id);
    boolean shopExistsByName(String name);
    boolean shopExistsByEmail(String email);
    boolean isShopExists(String name, String email);
}
