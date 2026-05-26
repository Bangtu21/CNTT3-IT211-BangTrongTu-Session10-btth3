package spring_boot.session10btth3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import spring_boot.session10btth3.model.dto.InventoryDto;
import spring_boot.session10btth3.model.dto.KeeperDto;
import spring_boot.session10btth3.model.dto.ProductDto;
import spring_boot.session10btth3.model.entity.Product;
import spring_boot.session10btth3.model.entity.WarehouseKeeper;
import spring_boot.session10btth3.service.InventoryService;
import spring_boot.session10btth3.service.ProductService;
import spring_boot.session10btth3.service.WarehouseKeeperService;

import java.util.List;

@RestController
public class InventoryController {
    private final ProductService productService;
    private final WarehouseKeeperService keeperService;
    private final InventoryService inventoryService;

    public InventoryController(ProductService productService, WarehouseKeeperService keeperService, InventoryService inventoryService) {
        this.productService = productService;
        this.keeperService = keeperService;
        this.inventoryService = inventoryService;
    }

    @PostMapping("/api/products")
    public Product createProduct(@RequestBody ProductDto dto) {
        return productService.create(dto);
    }

    @PostMapping("/api/keepers")
    public WarehouseKeeper createKeeper(@RequestBody KeeperDto dto) {
        return keeperService.create(dto);
    }

    @PostMapping("/api/inventory/import")
    public String importProduct(@RequestBody InventoryDto dto) {
        return inventoryService.importProduct(dto);
    }

    @PostMapping("/api/inventory/export")
    public String exportProduct(@RequestBody InventoryDto dto) {
        return inventoryService.exportProduct(dto);
    }

    @GetMapping("/api/inventory/low-stock")
    public List<Product> lowStock() {
        return inventoryService.lowStock();
    }
}
