package com.example.demo.exception;

public class DuplicateContractException extends RuntimeException {

    public DuplicateContractException(String contractId) {
        super("العقد بـ ContractId: " + contractId + " موجود بالفعل في النظام");
    }
}