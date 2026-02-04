package com.eidiko.exception;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

@ControllerAdvice
public class GenericExceptionHandler {

    @ExceptionHandler(OutOfStockException.class)
    public String outOfStockException(OutOfStockException e, Model model) {
        model.addAttribute("errorMessage", e.getMessage());
        return "business-error";
    }
}
