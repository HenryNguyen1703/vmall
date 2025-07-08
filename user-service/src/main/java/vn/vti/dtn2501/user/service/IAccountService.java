package vn.vti.dtn2501.user.service;

import java.io.IOException;
import vn.vti.dtn2501.user.payload.request.CreateAccountRequest;

public interface IAccountService {

  void createAccount(CreateAccountRequest request);
}
