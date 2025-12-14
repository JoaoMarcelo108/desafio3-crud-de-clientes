package com.joaomarcelo108.desafio3cruddeclientes.services.excepitons;

public class ResourceNotFoundException extends RuntimeException{
    public ResourceNotFoundException(String msg){
        super(msg);
    }
}
