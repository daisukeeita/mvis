package com.acolyptos.mvis.inspection.infrastructure.persistence.queueTicket;

import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Repository;

import com.acolyptos.mvis.inspection.domain.model.queueTicket.QueueTicket;
import com.acolyptos.mvis.inspection.infrastructure.persistence.queueTicket.entity.QueueTicketEntity;

@Repository
public class QueueTicketPersistenceAdapter {

  private final QueueTicketJpaRepository queueTicketJpaRepository;

  public QueueTicketPersistenceAdapter(
      QueueTicketJpaRepository queueTicketJpaRepository) {
    this.queueTicketJpaRepository = queueTicketJpaRepository;
  }

  public QueueTicket create(QueueTicket ticket) {
    QueueTicketEntity createdTicket = new QueueTicketEntity(
        ticket.getSiteCode(),
        ticket.getDate(),
        ticket.getPrefix(),
        ticket.getSequenceNumber(),
        ticket.getQueueKey(),
        ticket.getDisplay(),
        ticket.getStatus());

    QueueTicketEntity savedTicket = queueTicketJpaRepository.saveAndFlush(createdTicket);

    QueueTicket domainTicket = new QueueTicket(
        savedTicket.getSiteCode(),
        savedTicket.getDate(),
        savedTicket.getPrefix(),
        savedTicket.getSequenceNumber(),
        savedTicket.getQueueKey(),
        savedTicket.getDisplay(),
        savedTicket.getStatus());
    domainTicket.updateId(savedTicket.getId());
    domainTicket.updateIssuedAt(savedTicket.getIssuedAt());
    domainTicket.updateCompletedAt(null);
    domainTicket.updateCancelledAt(null);

    return domainTicket;
  }

  public QueueTicket updateTicket(UUID id, QueueTicket ticket) {
    QueueTicketEntity ticketEntity = queueTicketJpaRepository.getReferenceById(id);

    ticketEntity.updateStatus(ticket.getStatus());
    ticketEntity.updateCompletedAt(ticket.getCompletedAt());
    ticketEntity.updateCancelledAt(ticket.getCancelledAt());

    QueueTicketEntity updatedTicket = queueTicketJpaRepository.saveAndFlush(ticketEntity);

    QueueTicket domainTicket = new QueueTicket(
        updatedTicket.getSiteCode(),
        updatedTicket.getDate(),
        updatedTicket.getPrefix(),
        updatedTicket.getSequenceNumber(),
        updatedTicket.getQueueKey(),
        updatedTicket.getDisplay(),
        updatedTicket.getStatus());
    domainTicket.updateId(updatedTicket.getId());
    domainTicket.updateIssuedAt(updatedTicket.getIssuedAt());
    domainTicket.updateCompletedAt(updatedTicket.getCompletedAt());
    domainTicket.updateCancelledAt(updatedTicket.getCancelledAt());

    return domainTicket;
  }

  public Optional<QueueTicket> retrieveByQueueKey(String queueKey) {
    Optional<QueueTicketEntity> ticketEntity = queueTicketJpaRepository.findByQueueKey(queueKey);

    Optional<QueueTicket> retrievedTicket = ticketEntity.map(entity -> {
      QueueTicket domainTicket = new QueueTicket(
          entity.getSiteCode(),
          entity.getDate(),
          entity.getPrefix(),
          entity.getSequenceNumber(),
          entity.getQueueKey(),
          entity.getDisplay(),
          entity.getStatus());
      domainTicket.updateId(entity.getId());
      domainTicket.updateIssuedAt(entity.getIssuedAt());
      domainTicket.updateCompletedAt(entity.getCompletedAt());
      domainTicket.updateCancelledAt(entity.getCancelledAt());

      return domainTicket;
    });

    return retrievedTicket;
  }
}
