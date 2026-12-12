package com.innowise.academy.userdao.exception;

public class ResourceNotFoundException
extends RuntimeException
{
    public ResourceNotFoundException(String message)
    {
        super(message);
    }
}
