package vn.vti.dtn2501.user.exception;

import org.springframework.http.HttpStatus;
import vn.vti.dtn2501.common.api.exeption.VMallExceptionInfo;

public enum ExceptionEnum implements VMallExceptionInfo {
    BAD_REQUEST(
            "BAD_REQUEST",
            "Bad request",
            HttpStatus.BAD_REQUEST
    ),
    NOT_FOUND_USERNAME(
            "NOT_FOUND_USERNAME",
            "Username doesn't exist",
            HttpStatus.NOT_FOUND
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
