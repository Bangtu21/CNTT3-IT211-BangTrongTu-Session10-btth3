package spring_boot.session10btth3.service;

import spring_boot.session10btth3.model.dto.ProductDto;
import spring_boot.session10btth3.model.entity.Product;

public interface ProductService {
    Product create(ProductDto dto);
}
