package com.example.demo.model;


import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class ContractResponse {
    private ResponseDto response;

    @lombok.Data
    @lombok.Builder
    public static class ResponseDto {
        private String errorCode;
        private String errorMessage;
    }
}