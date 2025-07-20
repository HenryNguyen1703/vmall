package vn.vti.dtn2501.mall.service;

import vn.vti.dtn2501.mall.payload.request.CreateOrderDetailRequest;
import vn.vti.dtn2501.mall.payload.response.CreateOrderDetailResponse;

public interface IOrderDetailService {
    CreateOrderDetailResponse createOrderDetail(CreateOrderDetailRequest request);
}
