package learn.library.controllers;

import learn.library.domain.Result;
import learn.library.domain.ResultType;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.time.LocalDateTime;

public class ErrorResponse {
    private final LocalDateTime timestamp = LocalDateTime.now();
    private String message;

    public ErrorResponse(String message) {
        this.message = message;
    }

    public String getMessage() {
        return message;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    // Build a response from a simple message
    public static ResponseEntity<Object> build(String message) {
        return new ResponseEntity<>(
                new ErrorResponse(message),
                HttpStatus.INTERNAL_SERVER_ERROR
        );
    }

    public static <T> ResponseEntity<Object> build(Result<T> result){
        HttpStatus status = HttpStatus.INTERNAL_SERVER_ERROR;
        if(result.getType() == ResultType.BAD_REQUEST || result.getType() == ResultType.INVALID || result.getType() == null) {
            status = HttpStatus.BAD_REQUEST;
        }
        else if(result.getType() == ResultType.NOT_FOUND){
            status = HttpStatus.NOT_FOUND;
        }
        return new ResponseEntity<>(result.getMessages(), status);
    }
}
