package com.casestudy.pharma.exceptions;
/**
 * PharmaBusinessException is a custom exception class used
 * to handle business logic errors such as:
 * - Invalid input formats
 * - Duplicate batch code
 * - Missing medicine codes
 * - Weight being below allowed threshold, etc.
 */
public class PharmaBusinessException extends Exception{
    private int errorCode;
    public PharmaBusinessException(String message, int errorCode) {
        super(message);
        this.errorCode = errorCode;
    }
    public int getErrorCode() {
        return errorCode;
    }


}
