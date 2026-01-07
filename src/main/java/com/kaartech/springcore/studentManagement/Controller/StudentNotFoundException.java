package com.kaartech.springcore.studentManagement.Controller;

public class StudentNotFoundException extends RuntimeException {
    public StudentNotFoundException(String message) {
        super(message);
    }
}
