package com.example.board;


import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import java.util.Map;
@RestControllerAdvice(assignableTypes=CommentApiController.class)
public class ApiErrors {
 @ExceptionHandler(MethodArgumentNotValidException.class)
 ResponseEntity<?> validation(MethodArgumentNotValidException ex) {
  String message=ex.getBindingResult().getFieldErrors().stream().map(e->e.getDefaultMessage()).distinct().reduce((a,b)->a+" "+b).orElse("입력값을 확인하세요.");
  return ResponseEntity.badRequest().body(Map.of("message",message));
 }
 @ExceptionHandler(ResponseStatusException.class)
 ResponseEntity<?> missing(ResponseStatusException ex) { return ResponseEntity.status(ex.getStatusCode()).body(Map.of("message",ex.getReason()==null?"요청 오류":ex.getReason())); }
 @ExceptionHandler({HttpMessageNotReadableException.class,MethodArgumentTypeMismatchException.class})
 ResponseEntity<?> malformed(Exception ex) { return ResponseEntity.badRequest().body(Map.of("message","요청 형식을 확인하세요.")); }
}
