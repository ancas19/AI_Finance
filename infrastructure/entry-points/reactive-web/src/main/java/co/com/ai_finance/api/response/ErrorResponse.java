package co.com.ai_finance.api.response;

import java.time.LocalDateTime;
import java.util.List;

public record ErrorResponse(
        List<String> errors,
        String code,
        String detail,
        LocalDateTime timestamp
) {
}
