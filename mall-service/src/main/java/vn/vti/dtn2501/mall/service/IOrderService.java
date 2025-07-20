package vn.vti.dtn2501.mall.service;

import vn.vti.dtn2501.mall.payload.request.PaymentRequest;
import vn.vti.dtn2501.mall.payload.response.PaymentResponse;

public interface IOrderService {
    void createOrder();

    PaymentResponse payment(PaymentRequest request);
}
