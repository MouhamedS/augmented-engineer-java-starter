package com.it.exalt.belair.application;

import com.it.exalt.belair.domain.order.InsufficientTokenBalanceException;
import com.it.exalt.belair.domain.order.InsufficientGroupContributionsException;
import com.it.exalt.belair.domain.order.ItemOutOfStockException;
import com.it.exalt.belair.domain.order.OrderCannotBeCancelledException;
import com.it.exalt.belair.domain.order.OrderNotFoundException;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler({
            ItemOutOfStockException.class,
            InsufficientTokenBalanceException.class,
            InsufficientGroupContributionsException.class
    })
    public ResponseEntity<Void> handleOrderRejected() {
        return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }

    @ExceptionHandler(OrderCannotBeCancelledException.class)
    public ResponseEntity<Void> handleOrderCannotBeCancelled() {
        return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }

    @ExceptionHandler(OrderNotFoundException.class)
    public ResponseEntity<Void> handleOrderNotFound() {
        return ResponseEntity.notFound().build();
    }
}
