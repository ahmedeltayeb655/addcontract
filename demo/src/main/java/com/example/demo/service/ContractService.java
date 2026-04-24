package com.example.demo.service;

import com.example.demo.entity.ContractEntity;
import com.example.demo.exception.ContractNotFoundException;
import com.example.demo.exception.DuplicateContractException;
import com.example.demo.model.ContractRequest;
import com.example.demo.repository.ContractRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class ContractService {

    private final ContractRepository contractRepository;
    private final ErpClientService erpClientService;

    public ContractEntity saveContract(ContractRequest request,
                                       String clientMsgRef,
                                       String timestamp,
                                       String systemId) {

        log.info("📝 بدء حفظ عقد جديد - ContractId: {}", request.getData().getContractId());

        String contractId = request.getData().getContractId();

        // ✅ التحقق: هل العقد موجود بالفعل؟
        if (contractRepository.existsByContractId(contractId)) {
            log.error("❌ فشل الحفظ - العقد موجود بالفعل: {}", contractId);
            throw new DuplicateContractException(contractId);
        }

        ContractEntity entity = mapRequestToEntity(request, clientMsgRef, timestamp, systemId);
        ContractEntity savedEntity = contractRepository.save(entity);

        log.info("💾 تم حفظ العقد - ID: {}, ContractId: {}", savedEntity.getId(), savedEntity.getContractId());

        // إشعار ERP (منفصل مش هيفشل العملية)
        try {
            erpClientService.notifyErp(savedEntity.getContractId());
        } catch (Exception e) {
            log.warn("⚠️ فشل إشعار ERP: {}", e.getMessage());
        }

        return savedEntity;
    }

    public ContractEntity getContractByContractId(String contractId) {
        log.info("🔍 البحث عن عقد: {}", contractId);
        return contractRepository.findByContractId(contractId)
                .orElseThrow(() -> new ContractNotFoundException(contractId));
    }

    public List<ContractEntity> getAllContracts() {
        log.info("📋 جلب جميع العقود");
        return contractRepository.findAll();
    }

    public void deleteContract(String contractId) {
        log.info("🗑️ حذف عقد: {}", contractId);

        if (!contractRepository.existsByContractId(contractId)) {
            throw new ContractNotFoundException(contractId);
        }

        contractRepository.deleteByContractId(contractId);
        log.info("✅ تم حذف العقد: {}", contractId);
    }

    public boolean existsByContractId(String contractId) {
        return contractRepository.existsByContractId(contractId);
    }

    private ContractEntity mapRequestToEntity(ContractRequest request,
                                              String clientMsgRef,
                                              String timestamp,
                                              String systemId) {

        ContractRequest.DataDto data = request.getData();
        ContractEntity entity = new ContractEntity();

        entity.setContractId(data.getContractId());
        entity.setContractNumber(data.getContractNumber());
        entity.setContractName(data.getContractName());
        entity.setContractType(data.getContractType());
        entity.setContractStartDate(data.getContractStartDate());
        entity.setContractEndDate(data.getContractEndDate());
        entity.setCreationDate(data.getCreationDate());
        entity.setCreatedBy(data.getCreatedBy());
        entity.setLastUpdateDate(data.getLastUpdateDate());
        entity.setLastUpdatedBy(data.getLastUpdatedBy());
        entity.setClientMsgRef(clientMsgRef);
        entity.setTimestamp(timestamp);
        entity.setSystemId(systemId);
        entity.setReceivedAt(LocalDateTime.now());

        return entity;
    }
}