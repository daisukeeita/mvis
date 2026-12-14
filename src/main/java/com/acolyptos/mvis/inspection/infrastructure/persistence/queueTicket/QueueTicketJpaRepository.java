package com.acolyptos.mvis.inspection.infrastructure.persistence.queueTicket;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.acolyptos.mvis.inspection.infrastructure.persistence.queueTicket.entity.QueueTicketEntity;

public interface QueueTicketJpaRepository extends JpaRepository<QueueTicketEntity, UUID> {

  Optional<QueueTicketEntity> findByQueueKey(String queueKey);
}
