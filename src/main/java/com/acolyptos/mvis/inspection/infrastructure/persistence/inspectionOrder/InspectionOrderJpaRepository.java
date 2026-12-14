package com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder.entity.InspectionOrderJpaEntity;

public interface InspectionOrderJpaRepository extends JpaRepository<InspectionOrderJpaEntity, UUID> {

  Optional<InspectionOrderJpaEntity> findByReferenceCode(String referenceCode);

  boolean existsByReferenceCode(String referenceCode);
}
