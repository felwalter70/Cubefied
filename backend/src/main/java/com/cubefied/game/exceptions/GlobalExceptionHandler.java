package com.cubefied.game.exceptions;

import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.cubefied.game.services.exceptions.AuthorizationException;
import com.cubefied.game.services.exceptions.BusinessRuleException;
import com.cubefied.game.services.exceptions.InvalidFileException;
import com.cubefied.game.services.exceptions.ObjectNotFoundException;
import com.cubefied.game.services.exceptions.UniqueAttributeConflictException;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

import jakarta.servlet.http.HttpServletRequest;

import javax.security.sasl.AuthenticationException;

import lombok.extern.slf4j.Slf4j;

@Slf4j
@RestControllerAdvice 
public class GlobalExceptionHandler {
    @Value ("${spring.web.error.include-exception}")
    private boolean printStackTrace;

    @ExceptionHandler (MethodArgumentNotValidException.class)
    public ResponseEntity<ProblemDetail> handleValidationException(MethodArgumentNotValidException ex, HttpServletRequest request) {
        ProblemDetail detail = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);

        detail.setTitle("Erro de validação");

        String mensagens = ex.getBindingResult().getFieldErrors().stream()
        .map(err -> err.getField() + ": " + err.getDefaultMessage())
        .collect(java.util.stream.Collectors.joining(", "));


        detail.setDetail(mensagens);

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(detail);
    }

    @ExceptionHandler (ObjectNotFoundException.class)
    public ResponseEntity<ProblemDetail> handleNotFoundException(ObjectNotFoundException ex) {
        ProblemDetail details = ProblemDetail.forStatus(HttpStatus.NOT_FOUND);
        
        details.setTitle("Resource not found!");
        details.setDetail("Details: " + ex.getMessage());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(details);
    }

    @ExceptionHandler (AuthenticationException.class)
    public ResponseEntity<ProblemDetail> handleAuthenticationException(AuthenticationException ex) {
        ProblemDetail details = ProblemDetail.forStatus(HttpStatus.FORBIDDEN);

        details.setTitle("Authentication error");
        details.setDetail("Details: " + ex.getMessage());

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(details);
    }

    @ExceptionHandler (AuthorizationException.class)
    public ResponseEntity<ProblemDetail> handleAuthorizationException(AuthorizationException ex) {
        ProblemDetail details = ProblemDetail.forStatus(HttpStatus.FORBIDDEN);

        details.setTitle("Access denied");
        details.setDetail("Details: " + ex.getMessage());

        return ResponseEntity.status(HttpStatus.FORBIDDEN).body(details);
    }

    @ExceptionHandler (UniqueAttributeConflictException.class)
    public ResponseEntity<ProblemDetail> handleUniqueAttributeConflictException(UniqueAttributeConflictException ex) {
        ProblemDetail details = ProblemDetail.forStatus(HttpStatus.CONFLICT);

        details.setTitle("Conflito de registros");
        details.setDetail(ex.getMessage());

        return ResponseEntity.status(HttpStatus.CONFLICT).body(details);
    }

    @ExceptionHandler (BusinessRuleException.class)
    public ResponseEntity<ProblemDetail> handleBusinessRuleException(BusinessRuleException ex) {
        ProblemDetail details = ProblemDetail.forStatus(HttpStatus.UNPROCESSABLE_ENTITY);

        details.setTitle("Regra de negócio violada");
        details.setDetail(ex.getMessage());

        return ResponseEntity.status(HttpStatus.UNPROCESSABLE_ENTITY).body(details);
    }

    @ExceptionHandler (OptimisticLockingFailureException.class)
    public ResponseEntity<ProblemDetail> handleOptimisticLockingFailureException(OptimisticLockingFailureException ex) {
        ProblemDetail details = ProblemDetail.forStatus(HttpStatus.CONFLICT);

        details.setTitle("Conflito de registros");
        details.setDetail("O exemplar acabou de ser reservado por outra pessoa. Tente novamente.");

        return ResponseEntity.status(HttpStatus.CONFLICT).body(details);
    }

    @ExceptionHandler (InvalidFileException.class)
    public ResponseEntity<ProblemDetail> handleInvalidFileException(InvalidFileException ex) {
        ProblemDetail details = ProblemDetail.forStatus(HttpStatus.BAD_REQUEST);

        details.setTitle("Arquivo inválido");
        details.setDetail(ex.getMessage());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(details);
    }

    @ExceptionHandler (Exception.class)
    public ResponseEntity<ProblemDetail> handleUnhandledExceptions(Exception ex) {
        ProblemDetail details = ProblemDetail.forStatus(HttpStatus.INTERNAL_SERVER_ERROR);

        details.setTitle("Unknown exception (Internal server error)");
        details.setDetail("Details: " + ex.getMessage());

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(details);
    }
}