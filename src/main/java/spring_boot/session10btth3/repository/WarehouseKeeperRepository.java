package spring_boot.session10btth3.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring_boot.session10btth3.model.entity.WarehouseKeeper;

public interface WarehouseKeeperRepository extends JpaRepository<WarehouseKeeper, Long> {
}
