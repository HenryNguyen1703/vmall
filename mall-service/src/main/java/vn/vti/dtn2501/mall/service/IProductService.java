package vn.vti.dtn2501.mall.service;

import vn.vti.dtn2501.mall.payload.request.CreateProductRequest;
import vn.vti.dtn2501.mall.payload.response.CreateProductResponse;
import vn.vti.dtn2501.mall.payload.response.PaymentResponse;

public interface IProductService {
    CreateProductResponse create(CreateProductRequest request);

}
