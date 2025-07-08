package vn.vti.dtn2501.mall.service;

import vn.vti.dtn2501.mall.payload.request.CreateProductCategoryRequest;
import vn.vti.dtn2501.mall.payload.response.CreateProductCategoryResponse;

public interface IProductCategoryService {
  CreateProductCategoryResponse create(CreateProductCategoryRequest request);
}
