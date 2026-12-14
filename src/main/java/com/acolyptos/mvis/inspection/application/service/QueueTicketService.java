package com.acolyptos.mvis.inspection.application.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

import com.acolyptos.mvis.generator.access.GeneratorApi;
import com.acolyptos.mvis.generator.access.QueueNumber;
import com.acolyptos.mvis.inspection.domain.model.queueTicket.QueueTicket;
import com.acolyptos.mvis.inspection.domain.model.queueTicket.QueueTicketStatus;
import com.acolyptos.mvis.inspection.infrastructure.persistence.queueTicket.QueueTicketPersistenceAdapter;

import jakarta.persistence.EntityNotFoundException;
import jakarta.transaction.Transactional;

@Component
public class QueueTicketService {

  private final static Logger LOGGER = LoggerFactory.getLogger(QueueTicketService.class);

  private final GeneratorApi generatorApi;
  private final QueueTicketPersistenceAdapter queueTicketPersistenceAdapter;

  public QueueTicketService(
      GeneratorApi generatorApi,
      QueueTicketPersistenceAdapter queueTicketPersistenceAdapter) {
    this.generatorApi = generatorApi;
    this.queueTicketPersistenceAdapter = queueTicketPersistenceAdapter;
  }

  @Transactional
  public QueueTicket createTicket(
      String siteCode, String prefix) {

    QueueNumber queueNumber = generatorApi.nextQueue(siteCode, prefix);

    LOGGER.info("Generating Queue Ticket.");

    QueueTicketStatus status = QueueTicketStatus.WAITING;

    QueueTicket createdTicket = new QueueTicket(
        queueNumber.siteCode(),
        queueNumber.date(),
        queueNumber.prefix(),
        queueNumber.seq(),
        queueNumber.key(),
        queueNumber.display(),
        status);

    QueueTicket savedTicket = queueTicketPersistenceAdapter.create(createdTicket);

    LOGGER.info("Queue ticket generated successfully.");

    return savedTicket;
  }

  @Transactional
  public QueueTicket assignTicket(String queueKey) {
    // TODO: Update the needed values for the ticket.
    QueueTicketStatus status = QueueTicketStatus.ASSIGNED;

    QueueTicket existingTicket = queueTicketPersistenceAdapter.retrieveByQueueKey(queueKey)
        .orElseThrow(
            () -> new EntityNotFoundException(
                "Queue Ticket: " + "'" + queueKey + "'" + " does not exists."));

    existingTicket.updateStatus(status);

    QueueTicket updatedTicket = queueTicketPersistenceAdapter.updateTicket(
        existingTicket.getId(), existingTicket);

    return updatedTicket;
  }
}
