package co.com.ai_finance.model.common.exceptions;

import co.com.ai_finance.model.common.enums.ErrorCode;

public class EmailAlreadyExistsException extends DomainException{

    public EmailAlreadyExistsException(ErrorCode errorCode) {
        super(errorCode);
    }
}
