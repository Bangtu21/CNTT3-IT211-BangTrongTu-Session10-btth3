package spring_boot.session10btth3.service.impl;

import org.springframework.stereotype.Service;
import spring_boot.session10btth3.model.dto.KeeperDto;
import spring_boot.session10btth3.model.entity.WarehouseKeeper;
import spring_boot.session10btth3.repository.WarehouseKeeperRepository;
import spring_boot.session10btth3.service.WarehouseKeeperService;

@Service
public class WarehouseKeeperServiceImpl implements WarehouseKeeperService {
    private final WarehouseKeeperRepository keeperRepository;

    public  WarehouseKeeperServiceImpl(WarehouseKeeperRepository keeperRepository) {
        this.keeperRepository = keeperRepository;
    }

    @Override
    public WarehouseKeeper create(KeeperDto dto) {
        WarehouseKeeper keeper = new WarehouseKeeper();

        keeper.setFullName(dto.getFullName());
        keeper.setStaffCode(dto.getStaffCode());

        return keeperRepository.save(keeper);
    }
}
