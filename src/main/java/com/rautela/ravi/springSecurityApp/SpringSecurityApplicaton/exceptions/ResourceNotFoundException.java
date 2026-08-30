package com.rautela.ravi.springSecurityApp.SpringSecurityApplicaton.exceptions;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String message){
        super(message);
    }
}
