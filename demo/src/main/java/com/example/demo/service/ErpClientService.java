package com.example.demo.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

@Service
@RequiredArgsConstructor
@Slf4j
public class ErpClientService {

    private final RestClient restClient;

    // هنضيف المنطق بتاع الاتصال بـ ERP بعد كده
    public boolean notifyErp(String contractId) {
        log.info("📡 Notifying ERP system for contract: {}", contractId);
        // TODO: هنكملها بعد كده
        return true;
    }
}