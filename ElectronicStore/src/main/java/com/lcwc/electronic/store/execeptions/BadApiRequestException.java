package com.lcwc.electronic.store.execeptions;

public class BadApiRequestException extends RuntimeException {
    public BadApiRequestException(String message){
        super(message);
    }
    public BadApiRequestException (){
        super("Bad Request !!");
    }
}
