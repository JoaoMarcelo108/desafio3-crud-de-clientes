package com.joaomarcelo108.desafio3cruddeclientes.services.excepitons;

public class DataBaseException extends RuntimeException {
    public DataBaseException(String msg){
        super(msg);
    }
}
