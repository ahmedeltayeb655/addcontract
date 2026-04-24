package com.example.demo.repository;

import com.example.demo.entity.ContractEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ContractRepository extends JpaRepository<ContractEntity, Long> {

    /**
     * البحث عن عقد بواسطة ContractId (الطريقة الأولى - JPA magic)
     */
    Optional<ContractEntity> findByContractId(String contractId);

    /**
     * البحث عن عقود بواسطة contractName (بيحتوي على)
     */
    List<ContractEntity> findByContractNameContainingIgnoreCase(String contractName);

    /**
     * البحث عن عقود بواسطة createdBy
     */
    List<ContractEntity> findByCreatedBy(String createdBy);

    /**
     * البحث عن عقود في فترة زمنية محددة (الطريقة الثانية - Query مخصص)
     */
    @Query("SELECT c FROM ContractEntity c WHERE c.contractStartDate >= :startDate AND c.contractEndDate <= :endDate")
    List<ContractEntity> findContractsByDateRange(@Param("startDate") String startDate,
                                                  @Param("endDate") String endDate);

    /**
     * حذف عقد بواسطة ContractId
     */
    void deleteByContractId(String contractId);

    /**
     * التحقق من وجود عقد
     */
    boolean existsByContractId(String contractId);
}