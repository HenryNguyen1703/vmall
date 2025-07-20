package vn.vti.dtn2501.mall.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import vn.vti.dtn2501.common.api.response.ApiResponse;
import vn.vti.dtn2501.mall.payload.request.PaymentRequest;
import vn.vti.dtn2501.mall.payload.response.PaymentResponse;
import vn.vti.dtn2501.mall.service.IOrderService;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/orders")
public class OrderController {

    private final IOrderService orderService;

    @PostMapping
    public ResponseEntity<?> create(){
        orderService.createOrder();
        return ResponseEntity.ok("Created order");
    }

    @PutMapping
    public ResponseEntity<ApiResponse<PaymentResponse>> create(
            @RequestBody PaymentRequest request) {
        return new ResponseEntity<>(ApiResponse.success(orderService.payment(request)),
                HttpStatus.ACCEPTED);
    }
}
