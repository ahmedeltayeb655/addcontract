package com.example.demo.controller;

import com.example.demo.entity.ContractEntity;
import com.example.demo.model.ContractRequest;
import com.example.demo.model.ContractResponse;
import com.example.demo.service.ContractService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/oe-esb/sharedServicesSCM/serviceCategory")
@RequiredArgsConstructor
@Slf4j
public class ContractController {

    private final ContractService contractService;

    @PostMapping("/addContract")
    public ResponseEntity<ContractResponse> addContract(
            @RequestHeader(value = "X-STC-ESB-ClientMsgRef", required = true) String clientMsgRef,
            @RequestHeader(value = "X-STC-ESB-Timestamp", required = true) String timestamp,
            @RequestHeader(value = "X-STC-ESB-SystemId", required = true) String systemId,
            @RequestHeader(value = "Accept-Language", required = false, defaultValue = "en") String language,
            @Valid @RequestBody ContractRequest request) {

        log.info("📥 addContract request - ClientMsgRef: {}", clientMsgRef);

        ContractEntity saved = contractService.saveContract(request, clientMsgRef, timestamp, systemId);

        ContractResponse response = ContractResponse.builder()
                .response(ContractResponse.ResponseDto.builder()
                        .errorCode("200")
                        .errorMessage("success")
                        .build())
                .build();

        return ResponseEntity.ok(response);
    }

    @GetMapping("/contracts")
    public List<ContractEntity> getAllContracts() {
        log.info("📋 GET /contracts");
        return contractService.getAllContracts();
    }

    @GetMapping("/contracts/{contractId}")
    public ContractEntity getContract(@PathVariable String contractId) {
        log.info("🔍 GET /contracts/{}", contractId);
        return contractService.getContractByContractId(contractId);
    }

    @DeleteMapping("/contracts/{contractId}")
    public ResponseEntity<Void> deleteContract(@PathVariable String contractId) {
        log.info("🗑️ DELETE /contracts/{}", contractId);
        contractService.deleteContract(contractId);
        return ResponseEntity.noContent().build();
    }
}