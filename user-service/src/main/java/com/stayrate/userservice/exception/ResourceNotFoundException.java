package com.stayrate.userservice.exception;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(){
        super("Resource not found on Sever !");
    }
    public ResourceNotFoundException(String message){
        super(message);
    }

}
