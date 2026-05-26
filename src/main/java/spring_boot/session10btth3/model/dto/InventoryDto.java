package spring_boot.session10btth3.model.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class InventoryDto {
    private String sku;

    private Long quantity;

    private Long keeperId;
}
