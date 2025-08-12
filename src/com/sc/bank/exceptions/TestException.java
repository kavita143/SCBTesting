package com.sc.bank.exceptions;

import com.sc.bank.main.Test;

public class TestException extends Exception {

    private String msg;

    public TestException(String message) {
        super(message);
    }
}
