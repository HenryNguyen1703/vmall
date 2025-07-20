package vn.vti.dtn2501.user.service;

import vn.vti.dtn2501.user.payload.request.CreateAccountRequest;
import vn.vti.dtn2501.user.payload.response.AccountInformationResponse;

public interface IAccountService {

  void createAccount(CreateAccountRequest request);

  AccountInformationResponse getAccountInformation(String userName);
}
