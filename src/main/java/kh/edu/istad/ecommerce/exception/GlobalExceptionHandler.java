package kh.edu.istad.ecommerce.exception;

import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ResponseStatusException.class)
    public ResponseEntity<ApiErrorResponse<?>> handle(ResponseStatusException exception) {
       ApiErrorResponse<?> body = ApiErrorResponse.builder()
               .code(exception.getStatusCode().toString())
               .message(exception.getReason())
               .build();
       return ResponseEntity.status(exception.getStatusCode()).body(body);
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ProblemDetail handle(MethodArgumentNotValidException exception) {

        List<Map<String,Object>> errorList = new ArrayList<>();

        exception.getFieldErrors().forEach(fieldError -> {
            Map<String,Object> errorObject = new HashMap<>();
            errorObject.put("field", fieldError.getField());
            errorObject.put("reason", fieldError.getDefaultMessage());
            errorList.add(errorObject);
        });

        ProblemDetail problemDetail = ProblemDetail.forStatusAndDetail(
                exception.getStatusCode(),
                "Validation failed"
        );
        problemDetail.setProperty("errors", errorList);

        return problemDetail;
    }

}