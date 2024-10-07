package com.ppap.exception;

import com.ppap.domain.respone.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.nio.file.AccessDeniedException;
import java.rmi.ServerException;

@RestControllerAdvice
@Slf4j
public class GlobalExceptionHandler {

    @ExceptionHandler(value = MyServiceException.class)
    public Result myServerException(MyServiceException e) {
        return Result.error(e.getCode(),e.getMessage());
    }

    @ExceptionHandler(value = ServerException.class)
    public Result serverException(ServerException e) {
        return Result.error(e.getMessage());
    }
    @ExceptionHandler(value = AccessDeniedException.class)
    public Result globalAccessDeniedExceptionHandler(AccessDeniedException ex) {
        return Result.error(403, "You do not have permission to access.");
    }
    @ExceptionHandler(value = AuthenticationException.class)
    public Result globalAuthenticationExceptionHandler(RuntimeException ex) {
        return Result.error(401,ex.getMessage());
    }
}
