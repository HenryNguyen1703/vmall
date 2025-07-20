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
  ),
  PRODUCT_ERROR(
         "PRODUCT_ERROR",
         "Product name must not be null or empty and price > 0 and must not be null and product category id must not be null",
         HttpStatus.BAD_REQUEST
  ),
  NOT_FOUND_CATEGORY_ID(
          "NOT_FOUND_CATEGORY_ID",
          "Category id doesn't exist",
          HttpStatus.NOT_FOUND
  ),
  NOT_FOUND_PRODUCT_ID(
          "NOT_FOUND_PRODUCT_ID",
          "Product id doesn't exist",
          HttpStatus.NOT_FOUND
  ),
  NOT_FOUND_ORDER_ID(
          "NOT_FOUND_ORDER_ID",
          "Order id doesn't exist",
          HttpStatus.NOT_FOUND
  ),
  NOT_NULL_OR_LESS_THAN_OR_EQUAL_TO_ZERO(
          "NOT_NULL_OR_LESS_THAN_OR_EQUAL_TO_ZERO",
          "Order id, product id must not be null and order id, product id and quantity must be greater than zero",
          HttpStatus.BAD_REQUEST
  ),
  LIST_ORDER_IS_EMPTY(
          "LIST_ORDER_IS_EMPTY",
          "List order is empty",
          HttpStatus.BAD_REQUEST
  ),
  ORDER_IS_COMPLETED(
          "ORDER_IS_COMPLETED",
          "Order is completed",
          HttpStatus.BAD_REQUEST
  ),
  IS_CORRECT_USER_OF_ORDER(
          "IS_CORRECT_USER_OF_ORDER",
          "User of correct order",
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
