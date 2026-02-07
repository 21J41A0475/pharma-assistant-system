package com.casestudy.pharma.exceptions;
/**
 * PharmaException is a custom exception class used to handle
 * system-level or unexpected errors, such as database failures,
 * file access issues, or any internal technical problems.
 */
public class PharmaException extends Exception{
    public PharmaException(String message){
        super(message);
    }
    public PharmaException(String message, Throwable cause) {
        super(message, cause);
    }


}
