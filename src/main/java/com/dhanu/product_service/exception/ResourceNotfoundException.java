package com.dhanu.product_service.exception;

public class ResourceNotfoundException extends
    RuntimeException{

    public ResourceNotfoundException(String msg){
        super(msg);
    }
}
