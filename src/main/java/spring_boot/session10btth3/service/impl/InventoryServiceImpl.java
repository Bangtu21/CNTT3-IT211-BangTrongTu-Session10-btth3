package spring_boot.session10btth3.service.impl;

import jakarta.transaction.Transactional;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataAccessException;
import org.springframework.stereotype.Service;
import spring_boot.session10btth3.model.dto.InventoryDto;
import spring_boot.session10btth3.model.entity.Product;
import spring_boot.session10btth3.repository.ProductRepository;
import spring_boot.session10btth3.repository.WarehouseKeeperRepository;
import spring_boot.session10btth3.service.InventoryService;

import java.util.List;

@Service
@Slf4j
public class InventoryServiceImpl implements InventoryService {
    private final ProductRepository productRepository;
    private final WarehouseKeeperRepository keeperRepository;

    public InventoryServiceImpl(ProductRepository productRepository, WarehouseKeeperRepository keeperRepository) {
        this.productRepository = productRepository;
        this.keeperRepository = keeperRepository;
    }

    @Override
    @Transactional
    public String importProduct(InventoryDto dto) {
        try {
            Product product = productRepository.findBySku(dto.getSku())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy SKU {}", dto.getSku());
                        return new RuntimeException("SKU not found");
                    });

            keeperRepository.findById(dto.getKeeperId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy nhân viên kho {}", dto.getKeeperId());
                        return new RuntimeException("Keeper not found");
                    });

            product.setQuantity(product.getQuantity() + dto.getQuantity());
            productRepository.save(product);
            log.info("Nhập kho SKU={}, quantity={}", dto.getSku(), dto.getQuantity());
            return "Nhập kho thành công";

        } catch (DataAccessException e) {
            log.error("Lỗi database", e);
            throw e;
        }
    }

    @Override
    @Transactional
    public String exportProduct(InventoryDto dto) {
        try {
            Product product = productRepository.findBySku(dto.getSku())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy SKU {}", dto.getSku());
                        return new RuntimeException("SKU not found");
                    });

            keeperRepository.findById(dto.getKeeperId())
                    .orElseThrow(() -> {
                        log.warn("Không tìm thấy nhân viên kho {}", dto.getKeeperId());
                        return new RuntimeException("Keeper not found");
                    });

            if (dto.getQuantity() > product.getQuantity()) {
                log.warn("Xuất kho vượt tồn kho SKU={}", dto.getSku());
                throw new IllegalArgumentException("Số lượng xuất hàng vượt quá tồn kho hiện tại!");
            }

            productRepository.exportProduct(dto.getSku(), dto.getQuantity());

            log.info("Xuất kho SKU={}, quantity={}", dto.getSku(), dto.getQuantity());

            return "Xuất kho thành công";

        } catch (DataAccessException e) {
            log.error("Lỗi database", e);
            throw e;
        }
    }

    @Override
    public List<Product> lowStock() {
        return productRepository.findByQuantityLessThan(5L);
    }
}
