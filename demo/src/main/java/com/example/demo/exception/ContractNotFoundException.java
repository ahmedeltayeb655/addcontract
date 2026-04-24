package com.example.demo.exception;

public class ContractNotFoundException extends RuntimeException {

    public ContractNotFoundException(String contractId) {
        super("العقد بـ ContractId: " + contractId + " غير موجود");
    }
}