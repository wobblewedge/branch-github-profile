package com.branch.github.profile.controller;

import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.ErrorResponseException;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseBody;
import target.com.branch.github.profile.models.ErrorResponse;

import java.io.IOException;

@Component
@ControllerAdvice
@Slf4j
public class ControllerExceptionHandler  {



    @ExceptionHandler(ErrorResponseException.class)
    @ResponseBody
    public ErrorResponse noHandlerFound() {
        ErrorResponse response = new ErrorResponse();
        response.setStatus(HttpStatus.NOT_FOUND.toString());
        response.setMessage("Mapping not found in server.");
        return response;
    }


    @ExceptionHandler(IOException.class)
    @ResponseBody
    public ErrorResponse noUserFoundException() {
        ErrorResponse response = new ErrorResponse();
        response.setStatus(HttpStatus.NO_CONTENT.toString());
        response.setMessage("Github user not found.");
        return response;
    }
}
