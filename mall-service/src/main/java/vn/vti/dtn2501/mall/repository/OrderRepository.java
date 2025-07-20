package vn.vti.dtn2501.mall.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.vti.dtn2501.mall.entity.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {
}
