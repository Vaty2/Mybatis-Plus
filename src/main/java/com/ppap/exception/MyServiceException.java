package com.ppap.exception;

import lombok.Getter;

import java.io.Serial;

@Getter
public class MyServiceException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    private Integer code;

    private String message;

    private String detailMessage;

//    public ServiceException() {
//    }

    public MyServiceException(String message) {
        this.message = message;
    }

    public MyServiceException(Integer code,String message) {
        this.message = message;
        this.code = code;
    }

    public MyServiceException setMessage(String message) {
        this.message = message;
        return this;
    }

}
