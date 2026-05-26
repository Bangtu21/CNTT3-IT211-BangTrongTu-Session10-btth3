package spring_boot.session10btth3.service;

import spring_boot.session10btth3.model.dto.KeeperDto;
import spring_boot.session10btth3.model.entity.WarehouseKeeper;

public interface WarehouseKeeperService {
    WarehouseKeeper create(KeeperDto dto);
}
