package co.com.ai_finance.api.exceptions;

import co.com.ai_finance.api.response.ErrorResponse;
import co.com.ai_finance.model.common.enums.ErrorCode;
import co.com.ai_finance.model.common.exceptions.EmailAlreadyExistsException;
import co.com.ai_finance.model.common.exceptions.ValidationFieldsException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ServerWebExchange;
import reactor.core.publisher.Mono;

import java.time.OffsetDateTime;
import java.time.ZoneId;
import java.time.temporal.TemporalAccessor;
import java.util.List;

@Slf4j
@RestControllerAdvice
public class CustomExceptionHandler {

    @ExceptionHandler(ValidationFieldsException.class)
    public Mono<ResponseEntity<ProblemDetail>> handleValidationFieldsException(ValidationFieldsException ex, ServerWebExchange exchange) {
        log.error("ValidationFieldsException: {}",ex.getMessage(), ex);
        ProblemDetail problemDetail=ProblemDetail.forStatusAndDetail(
                HttpStatus.valueOf(ex.getErrorCode().getStatusCode()),
                ex.getMessage()
        );
        problemDetail.setTitle("Data Error");
        problemDetail.setInstance(exchange.getRequest().getURI());
        problemDetail.setProperty("errores",ex.getErrors());
        problemDetail.setProperty("timestamp", OffsetDateTime.now());
        return Mono.just(
                ResponseEntity.status(HttpStatus.valueOf(ex.getErrorCode().getStatusCode()))
                        .body(problemDetail)
        );
    }


    @ExceptionHandler(EmailAlreadyExistsException.class)
    public Mono<ResponseEntity<ProblemDetail>> handleBadRequestException(EmailAlreadyExistsException ex, ServerWebExchange exchange) {
        log.error("BadRequestException: {}",ex.getMessage(), ex);
        ProblemDetail problemDetail=ProblemDetail.forStatusAndDetail(
                HttpStatus.valueOf(ex.getErrorCode().getStatusCode()),
                ex.getMessage()
        );
        problemDetail.setTitle("Internal Error");
        problemDetail.setInstance(exchange.getRequest().getURI());
        return Mono.just(
                ResponseEntity.status(HttpStatus.valueOf(ex.getErrorCode().getStatusCode()))
                        .body(problemDetail)
        );
    }

    @ExceptionHandler(Exception.class)
    public Mono<ResponseEntity<ProblemDetail>> handleGlobalExceptions(Exception ex, ServerWebExchange exchange) {
        log.error("An unexpected error occurred: ", ex);
        ProblemDetail problemDetail=ProblemDetail.forStatusAndDetail(
                HttpStatus.INTERNAL_SERVER_ERROR,
                ErrorCode.ERROR_MESSAGE_GLOBAL_EXCEPTION.getMessage()
        );
        problemDetail.setTitle("Internal Error");
        problemDetail.setInstance(exchange.getRequest().getURI());
        return Mono.just(
                ResponseEntity
                        .status(HttpStatus.INTERNAL_SERVER_ERROR)
                        .body(problemDetail)
        );
    }


    private List<String> parseErrorMessages(String messages) {
        return List.of(messages.split(","));
    }
}
