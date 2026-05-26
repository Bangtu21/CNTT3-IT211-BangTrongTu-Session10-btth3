package spring_boot.session10btth3.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProductDto {
    private String name;

    private Long quantity;

    private String sku;
}
