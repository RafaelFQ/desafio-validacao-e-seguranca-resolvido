package com.devsuperior.bds04.controllers.exceptions;

import com.devsuperior.bds04.services.exceptions.DatabaseException;
import com.devsuperior.bds04.services.exceptions.ResourceNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

@RestControllerAdvice
public class ResourceExceptionHandler {

   @ExceptionHandler(ResourceNotFoundException.class)
   public ResponseEntity<String> resourceNotFound(
         ResourceNotFoundException e,
         HttpServletRequest request) {

      return ResponseEntity.status(HttpStatus.NOT_FOUND).body(e.getMessage());
   }

   @ExceptionHandler(DatabaseException.class)
   public ResponseEntity<String> database(
         DatabaseException e,
         HttpServletRequest request) {

      return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
   }
}
