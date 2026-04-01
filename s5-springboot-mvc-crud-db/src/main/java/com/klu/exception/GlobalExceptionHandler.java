package com.klu.exception;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@ControllerAdvice
public class GlobalExceptionHandler 
{
    @ExceptionHandler(StudentNotfoundexception.class)
    public ResponseEntity<String> handleStudentNotFound(StudentNotfoundexception ex)
    {
        return new ResponseEntity<>(ex.getMessage(), HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<String> handleGeneral(Exception ex)
    {
        return new ResponseEntity<>("Internal Server Error: " + ex.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
    }
}