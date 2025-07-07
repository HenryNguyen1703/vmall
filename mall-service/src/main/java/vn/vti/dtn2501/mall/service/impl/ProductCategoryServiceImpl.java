package vn.vti.dtn2501.mall.service.impl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import vn.vti.dtn2501.mall.entity.ProductCategory;
import vn.vti.dtn2501.mall.repository.ProductCategoryRepository;
import vn.vti.dtn2501.mall.service.IProductCategoryService;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProductCategoryServiceImpl implements IProductCategoryService {
  private final ProductCategoryRepository categoryRepo;

  @Override
  public ProductCategory create(ProductCategory productCategory) {
    log.info("Create ProductCategory: [{}]",
        productCategory);
    //TODO Logic kiem tra tinh hop le ve thuan phong my tuc cho ten cua category
    return categoryRepo.save(productCategory);
  }
}
