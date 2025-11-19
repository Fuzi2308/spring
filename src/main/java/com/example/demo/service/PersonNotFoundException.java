package com.example.demo.service;

public class PersonNotFoundException extends RuntimeException {

    public PersonNotFoundException(int index) {
        super("Person with index " + index + " not found");
    }
}
