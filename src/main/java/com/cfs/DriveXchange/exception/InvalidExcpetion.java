package com.cfs.DriveXchange.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.FAILED_DEPENDENCY)
public class InvalidExcpetion extends RuntimeException{

    public InvalidExcpetion(String message) {
        super(message);
    }
}
