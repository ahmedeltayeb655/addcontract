package com.example.demo.model;


import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class ContractRequest {

    @NotNull(message = "data object cannot be null")
    @Valid  // عشان يتأكد من الـ fields جوا الـ data object
    @JsonProperty("data")
    private DataDto data;

    @Data
    public static class DataDto {

        @NotBlank(message = "contractId is mandatory")
        @JsonProperty("contractId")
        private String contractId;

        @NotBlank(message = "contractNumber is mandatory")
        @JsonProperty("contractNumber")
        private String contractNumber;

        @NotBlank(message = "contractName is mandatory")
        @JsonProperty("contractName")
        private String contractName;

        @JsonProperty("contractType")
        private String contractType;

        @NotBlank(message = "contractStartDate is mandatory")
        @JsonProperty("contractStartDate")
        private String contractStartDate;

        @NotBlank(message = "contractEndDate is mandatory")
        @JsonProperty("contractEndDate")
        private String contractEndDate;

        @JsonProperty("creationDate")
        private String creationDate;

        @JsonProperty("createdBy")
        private String createdBy;

        @JsonProperty("lastUpdateDate")
        private String lastUpdateDate;

        @JsonProperty("lastUpdatedBy")
        private String lastUpdatedBy;
    }
}