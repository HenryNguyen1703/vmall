package vn.vti.dtn2501.mall.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.*;
import vn.vti.dtn2501.common.api.response.ApiResponse;
import org.springframework.http.ResponseEntity;
import vn.vti.dtn2501.mall.client.AccountClient;
import vn.vti.dtn2501.mall.payload.request.CreateProductRequest;
import vn.vti.dtn2501.mall.payload.response.AccountInformationResponse;
import vn.vti.dtn2501.mall.payload.response.CreateProductResponse;
import vn.vti.dtn2501.mall.service.IProductService;

@RestController
@RequestMapping("/api/v1/products")
@RequiredArgsConstructor
public class ProductController {

    private final IProductService productService;
//    private final AccountClient accountClient;

//    @Value("${sale.percent}")
//    private int salePercent;
//
//    @GetMapping("/api/hello")
//    public String hello(@AuthenticationPrincipal Jwt jwt) {
//        String username = jwt.getSubject();
//        return "Hello, " + username;
//    }
//
//    @GetMapping("/percent")
//    public String percent(){
//        int i = 100;
//        int sale = i + salePercent;
//        return "Hello, " + sale;
//    }


//    @GetMapping
//    public ResponseEntity<ApiResponse<AccountInformationResponse>> response(@AuthenticationPrincipal Jwt jwt){
//        String username = jwt.getSubject();
//        return new ResponseEntity<>(ApiResponse.success(accountClient.getAccountInformation(username)),
//                HttpStatus.FOUND);
//    }

    @PostMapping
    public ResponseEntity<ApiResponse<CreateProductResponse>> create(
            @RequestBody CreateProductRequest request) {
        return new ResponseEntity<>(ApiResponse.success(productService.create(request)),
                HttpStatus.CREATED);
    }
}
