package com.bootcamp18.tradeservice.exception;

import com.bootcamp18.tradeservice.dto.response.BaseResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

import java.util.ArrayList;

@ControllerAdvice
public class GlobalExceptionHandler {
    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<BaseResponse<Object>> handleMethodArgumentNotValidException(MethodArgumentNotValidException exception){
        ArrayList<String> errorMessages = new ArrayList<>();
        exception.getBindingResult().getFieldErrors().forEach(e -> errorMessages.add(e.getDefaultMessage()));

        BaseResponse<Object> response = new BaseResponse<>();
        response.setData(errorMessages);
        response.setStatus("F");
        response.setMessage("Validation Error!");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<BaseResponse<Object>> handleBadRequestException(BadRequestException exception){
        BaseResponse<Object> response = new BaseResponse<>();
        response.setData(null);
        response.setMessage(exception.getMessage());
        response.setStatus("F");
        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<BaseResponse<Object>> handleNotFoundException(NotFoundException exception){
        BaseResponse<Object> response = new BaseResponse<>();
        response.setData(null);
        response.setMessage(exception.getMessage());
        response.setStatus("F");
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(response);
    }

    @ExceptionHandler(UnauthorizedException.class)
    public ResponseEntity<BaseResponse<Object>> handleUnauthorizedException(UnauthorizedException exception){
        BaseResponse<Object> response = new BaseResponse<>();
        response.setData(null);
        response.setMessage(exception.getMessage());
        response.setStatus("F");
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(response);
    }
}
