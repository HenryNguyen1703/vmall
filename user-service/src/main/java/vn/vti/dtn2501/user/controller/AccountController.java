package vn.vti.dtn2501.user.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.vti.dtn2501.user.payload.request.CreateAccountRequest;
import vn.vti.dtn2501.user.service.IAccountService;

@RequestMapping(value = "/api/v1/accounts")
@RestController
@RequiredArgsConstructor
public class AccountController {

  private final IAccountService accountService;

  @PostMapping
  public ResponseEntity<Void> createAccount(
      @Valid @RequestBody CreateAccountRequest request
  ) {
    accountService.createAccount(request);
    return ResponseEntity.noContent().build();
  }
}
