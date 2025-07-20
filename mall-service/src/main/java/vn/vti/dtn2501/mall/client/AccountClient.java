package vn.vti.dtn2501.mall.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import vn.vti.dtn2501.mall.payload.response.AccountInformationResponse;

@FeignClient(name = "user-service")
public interface AccountClient {


    @GetMapping("/internal/api/v1/accounts")
    AccountInformationResponse getAccountInformation(@RequestParam String userName);
}
