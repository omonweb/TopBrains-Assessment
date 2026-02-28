package com.bank.exception;

public class LimitExceededException extends Exception{

        public LimitExceededException(String message) {
            super(message);
        }
    }
