package spring_boot.session10btth3.service;

import spring_boot.session10btth3.model.dto.InventoryDto;
import spring_boot.session10btth3.model.entity.Product;

import java.util.List;

public interface InventoryService {
    String importProduct(InventoryDto dto);
    String exportProduct(InventoryDto dto);
    List<Product> lowStock();
}
