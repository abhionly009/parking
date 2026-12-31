package com.agh.parking.exception;

public class ResourceNotFoundException extends RuntimeException{

    public ResourceNotFoundException(String message){
       super(message);
    }
}
