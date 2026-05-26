package spring_boot.session10btth3.service.impl;

import org.springframework.stereotype.Service;
import spring_boot.session10btth3.model.dto.ProductDto;
import spring_boot.session10btth3.model.entity.Product;
import spring_boot.session10btth3.repository.ProductRepository;
import spring_boot.session10btth3.service.ProductService;

@Service
public class ProductServiceImpl implements ProductService {
    private final ProductRepository productRepository;

    public ProductServiceImpl(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    @Override
    public Product create(ProductDto dto) {
        Product product = new Product();

        product.setName(dto.getName());
        product.setQuantity(dto.getQuantity());
        product.setSku(dto.getSku());

        return productRepository.save(product);
    }
}
