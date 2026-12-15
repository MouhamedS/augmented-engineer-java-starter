package com.it.exalt.belair.application;

import com.it.exalt.belair.domain.order.ItemOutOfStockException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ItemOutOfStockException.class)
    public ResponseEntity<Void> handleItemOutOfStock() {
        return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }
}
