package co.com.ai_finance.model.common.exceptions;

import co.com.ai_finance.model.common.enums.ErrorCode;

import java.util.Map;

public class ValidationFieldsException extends DomainException {
    private final Map<String, Object> errors;

    public ValidationFieldsException(ErrorCode errorCode, Map<String, Object> errors) {
        super(errorCode);
        this.errors = errors;
    }

    public Map<String, Object> getErrors() {
        return errors;
    }
}
