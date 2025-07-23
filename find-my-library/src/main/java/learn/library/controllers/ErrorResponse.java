package learn.library.controllers;

import learn.library.domain.Result;
import learn.library.domain.ResultType;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class ErrorResponse {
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
