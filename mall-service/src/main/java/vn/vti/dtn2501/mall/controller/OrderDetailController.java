package vn.vti.dtn2501.mall.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.vti.dtn2501.common.api.response.ApiResponse;
import vn.vti.dtn2501.mall.payload.request.CreateOrderDetailRequest;
import vn.vti.dtn2501.mall.payload.response.CreateOrderDetailResponse;
import vn.vti.dtn2501.mall.service.IOrderDetailService;

@RestController
@RequestMapping("/api/v1/order_details")
@RequiredArgsConstructor
public class OrderDetailController {
    private final IOrderDetailService orderDetailService;

    @PostMapping
    public ResponseEntity<ApiResponse<CreateOrderDetailResponse>> create(
            @RequestBody CreateOrderDetailRequest request) {
        return new ResponseEntity<>(ApiResponse.success(orderDetailService.createOrderDetail(request)),
                HttpStatus.CREATED);
    }
}
