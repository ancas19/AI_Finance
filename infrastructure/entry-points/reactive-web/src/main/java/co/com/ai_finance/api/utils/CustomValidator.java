package co.com.ai_finance.api.utils;

import co.com.ai_finance.model.common.exceptions.EmailAlreadyExistsException;
import co.com.ai_finance.model.common.exceptions.ValidationFieldsException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import org.springframework.validation.*;
import reactor.core.publisher.Mono;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

import static co.com.ai_finance.model.common.enums.ErrorCode.ERROR_MESSAGE_FIELDS_VALIDATION;

@Component
@RequiredArgsConstructor
public class CustomValidator {
    private final Validator validator;

    public<T> Mono <T> validate(T dto) {
        Errors errors = new BeanPropertyBindingResult(dto, dto.getClass().getName());
        validator.validate(dto, errors);
        if (errors.hasErrors()) {
            Map<String,Object> exceptionInformation=errors.getAllErrors()
                    .stream()
                    .collect(Collectors.toMap(
                            error -> error instanceof FieldError fieldError
                                    ? fieldError.getField().trim()
                                    : error.getObjectName(),
                            ObjectError::getDefaultMessage,
                            (existing, replacement) -> existing,
                            LinkedHashMap::new
                    ));

            return Mono.error(new ValidationFieldsException(ERROR_MESSAGE_FIELDS_VALIDATION,exceptionInformation));
        }
        return Mono.just(dto);
    }

}
