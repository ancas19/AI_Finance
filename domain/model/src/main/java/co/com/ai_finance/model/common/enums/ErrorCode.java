package co.com.ai_finance.model.common.enums;

public enum ErrorCode {
    ERROR_MESSSAGE_EMAIL_ALREADY_EXISTS("Already exists a user wit that email",409),
    ERROR_MESSAGE_FIELDS_VALIDATION("Error while the system was validating the request",400),
    ERROR_MESSAGE_GLOBAL_EXCEPTION("An internal server exception aoccurs.",500);

    private final String message;
    private final Integer statusCode;

    ErrorCode(String message, Integer statusCode) {
        this.statusCode = statusCode;
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public Integer getStatusCode() {
        return statusCode;
    }
}
