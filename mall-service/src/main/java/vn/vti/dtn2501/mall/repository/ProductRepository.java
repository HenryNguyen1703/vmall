package vn.vti.dtn2501.mall.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vn.vti.dtn2501.mall.entity.Product;

public interface IProductRepository extends JpaRepository<Product, Long> {
}
