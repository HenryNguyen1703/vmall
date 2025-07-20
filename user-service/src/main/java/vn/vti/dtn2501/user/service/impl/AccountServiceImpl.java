package vn.vti.dtn2501.user.service.impl;

import java.io.IOException;
import java.nio.file.AccessDeniedException;
import java.util.Collections;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import vn.vti.dtn2501.common.api.exeption.VMallException;
import vn.vti.dtn2501.queue.common.Producer;
import vn.vti.dtn2501.user.client.NotificationClient;
import vn.vti.dtn2501.user.entity.UserEntity;
import vn.vti.dtn2501.user.exception.ExceptionEnum;
import vn.vti.dtn2501.user.payload.request.CreateAccountRequest;
import vn.vti.dtn2501.user.payload.request.SendNotificationRequest;
import vn.vti.dtn2501.user.payload.response.AccountInformationResponse;
import vn.vti.dtn2501.user.repository.UserRepository;
import vn.vti.dtn2501.user.service.IAccountService;

@Service
@RequiredArgsConstructor
@Slf4j
public class AccountServiceImpl implements IAccountService {

  private final UserRepository userRepository;
  private final PasswordEncoder passwordEncoder;
  private final NotificationClient notificationClient;
  private final Producer<SendNotificationRequest> producer;

  @Value("${aws.s3.cdn-domain:domain}")
  private String cdnDomain;

  @Override
  @Transactional
  public void createAccount(CreateAccountRequest request) {
    try {
      log.info("(createAccount)Starting to create account with username: [{}]",
          request.getUsername());

      // Create new user with NORMAL_USER role
      var userEntity = new UserEntity();
      userEntity.setUsername(request.getUsername());
      userEntity.setPassword(passwordEncoder.encode(request.getPassword()));
      userEntity.setEmail(request.getEmail());
      userEntity.setPhone(request.getPhone());

      userRepository.save(userEntity);

      log.info(
          "(createAccount)Successfully created account for username: [{}] with NORMAL_USER role",
          request.getUsername());

      SendNotificationRequest sendNotificationRequest = new SendNotificationRequest();
      sendNotificationRequest.setTo(userEntity.getEmail());
      sendNotificationRequest.setContent("Dang ky tai khoan thanh cong!!!");
//      notificationClient.sendNotification(sendNotificationRequest);
      producer.fire(sendNotificationRequest);
      log.info("(createAccount)Send notification to user [{}] done!",
          userEntity.getUsername());
    } catch (Exception e) {
      log.error("(createAccount)Exception when creating account username: [{}] with message: [{}]",
          request.getUsername(),
          e.getMessage(),
          e);
      throw e;
    }
  }

  @Override
  public AccountInformationResponse getAccountInformation(String userName) {
    UserEntity user = userRepository.findByUsername(userName)
            .orElseThrow(() -> new VMallException(ExceptionEnum.NOT_FOUND_USERNAME));
    AccountInformationResponse accountInformationResponse = new AccountInformationResponse();
    accountInformationResponse.setPhone(user.getPhone());
    accountInformationResponse.setEmail(user.getEmail());
    accountInformationResponse.setUserName(user.getUsername());
    return accountInformationResponse;
  }
}
