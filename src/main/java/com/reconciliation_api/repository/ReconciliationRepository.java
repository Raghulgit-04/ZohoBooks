package com.reconciliation_api.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.reconciliation_api.entity.ReconciliationData;

public interface ReconciliationRepository extends JpaRepository<ReconciliationData, Long> {
}