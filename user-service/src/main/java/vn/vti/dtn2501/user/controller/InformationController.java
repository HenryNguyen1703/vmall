package vn.vti.dtn2501.user.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import vn.vti.dtn2501.user.payload.response.AccountInformationResponse;
import vn.vti.dtn2501.user.service.IAccountService;

@RestController
@RequestMapping("/internal/api/v1/accounts")
@RequiredArgsConstructor
public class InformationController {
    private final IAccountService accountService;

    @GetMapping
    AccountInformationResponse getAccountInformation(@RequestParam String userName) {
        return accountService.getAccountInformation(userName);
    }
}
