package implementation;

import com.shopmaster.dto.ShopRequestDTO;
import com.shopmaster.entity.Shop;
import com.shopmaster.exception.ShopNotFoundException;
import com.shopmaster.repository.ShopRepository;
import com.shopmaster.service.ShopService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;           // ← IMPORT THIS
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service                                          // ← ADD THIS ANNOTATION HERE
@Transactional
public class ShopServiceImpl implements ShopService {
    
    @Autowired
    private ShopRepository shopRepository;
    
    @Override
    public Shop createShop(ShopRequestDTO shopRequestDTO) {
        // Check if shop already exists
        if (shopExistsByName(shopRequestDTO.getName())) {
            throw new RuntimeException("Shop with name '" + shopRequestDTO.getName() + "' already exists");
        }
        
        if (shopExistsByEmail(shopRequestDTO.getEmail())) {
            throw new RuntimeException("Shop with email '" + shopRequestDTO.getEmail() + "' already exists");
        }
        
        Shop shop = new Shop();
        shop.setName(shopRequestDTO.getName());
        shop.setAddress(shopRequestDTO.getAddress());
        shop.setOwnerName(shopRequestDTO.getOwnerName());
        shop.setPhoneNumber(shopRequestDTO.getPhoneNumber());
        shop.setEmail(shopRequestDTO.getEmail());
        
        return shopRepository.save(shop);
    }
    
    @Override
    @Transactional(readOnly = true)
    public Shop getShopById(Integer id) {
        return shopRepository.findById(id)
                .orElseThrow(() -> new ShopNotFoundException("Shop not found with id: " + id));
    }
    
    @Override
    @Transactional(readOnly = true)
    public Shop getShopByName(String name) {
        return shopRepository.findByName(name)
                .orElseThrow(() -> new ShopNotFoundException("Shop not found with name: " + name));
    }
    
    @Override
    @Transactional(readOnly = true)
    public List<Shop> getAllShops() {
        return shopRepository.findAll();
    }
    
    @Override
    public Shop updateShop(Integer id, ShopRequestDTO shopRequestDTO) {
        Shop existingShop = getShopById(id);
        
        // Check if new name conflicts with other shops
        if (!existingShop.getName().equals(shopRequestDTO.getName()) 
                && shopExistsByName(shopRequestDTO.getName())) {
            throw new RuntimeException("Another shop with name '" + shopRequestDTO.getName() + "' already exists");
        }
        
        // Check if new email conflicts with other shops
        if (!existingShop.getEmail().equals(shopRequestDTO.getEmail()) 
                && shopExistsByEmail(shopRequestDTO.getEmail())) {
            throw new RuntimeException("Another shop with email '" + shopRequestDTO.getEmail() + "' already exists");
        }
        
        existingShop.setName(shopRequestDTO.getName());
        existingShop.setAddress(shopRequestDTO.getAddress());
        existingShop.setOwnerName(shopRequestDTO.getOwnerName());
        existingShop.setPhoneNumber(shopRequestDTO.getPhoneNumber());
        existingShop.setEmail(shopRequestDTO.getEmail());
        
        return shopRepository.save(existingShop);
    }
    
    @Override
    public void deleteShop(Integer id) {
        Shop shop = getShopById(id);
        shopRepository.delete(shop);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean shopExistsByName(String name) {
        return shopRepository.existsByName(name);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean shopExistsByEmail(String email) {
        return shopRepository.existsByEmail(email);
    }
    
    @Override
    @Transactional(readOnly = true)
    public boolean isShopExists(String name, String email) {
        return shopExistsByName(name) || shopExistsByEmail(email);
    }
}