package vn.vti.dtn2501.mall.exception;

import org.springframework.http.HttpStatus;
import vn.vti.dtn2501.common.api.exeption.VMallExceptionInfo;

public enum ExceptionEnum implements VMallExceptionInfo {
  BAD_REQUEST(
      "BAD_REQUEST",
          "Bad request",
      HttpStatus.BAD_REQUEST
      ),
  CATEGORY_NAME_MUST_NOT_NULL_OR_EMPTY(
      "CATEGORY_NAME_MUST_NOT_NULL_OR_EMPTY",
      "Category name must not be null or empty",
      HttpStatus.BAD_REQUEST
  );

  private final String errorCode;
  private final String errorDescription;
  private final HttpStatus httpStatus;

  ExceptionEnum(String errorCode, String errorDescription, HttpStatus httpStatus) {
    this.errorCode = errorCode;
    this.errorDescription = errorDescription;
    this.httpStatus = httpStatus;
  }
  @Override
  public String getErrorCode() {
    return this.errorCode;
  }

  @Override
  public String getErrorDescription() {
    return this.errorDescription;
  }

  @Override
  public HttpStatus getHttpStatus() {
    return this.httpStatus;
  }
}
