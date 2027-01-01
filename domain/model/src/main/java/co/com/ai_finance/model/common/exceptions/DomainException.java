package co.com.ai_finance.model.common.exceptions;

import co.com.ai_finance.model.common.enums.ErrorCode;

public abstract class DomainException extends RuntimeException {
    private final ErrorCode errorCode;

    public DomainException(ErrorCode errorCode) {
        super(errorCode.getMessage());
        this.errorCode = errorCode;
    }

    public ErrorCode getErrorCode() {
        return errorCode;
    }
}
