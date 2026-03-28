package com.chandan.todotask.exception;

import org.springframework.stereotype.Component;

@Component
public class RecordNotFoundException extends  RuntimeException{

    public RecordNotFoundException(String message) {

        super(message);
    }

    public RecordNotFoundException(){



    }
}
