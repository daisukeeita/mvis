package com.acolyptos.mvis.inspection.domain.model.queueTicket;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

public class QueueTicket {

  private UUID id;
  private String siteCode;
  private LocalDate date;
  private String prefix;
  private Integer sequenceNumber;
  private String queueKey;
  private String display;
  private QueueTicketStatus status = QueueTicketStatus.WAITING;
  private Instant issuedAt;
  private Instant completedAt;
  private Instant cancelledAt;

  protected QueueTicket() {
  }

  public QueueTicket(
      String siteCode,
      LocalDate date,
      String prefix,
      Integer sequenceNumber,
      String queueKey,
      String display,
      QueueTicketStatus status) {
    this.siteCode = siteCode;
    this.date = date;
    this.prefix = prefix;
    this.sequenceNumber = sequenceNumber;
    this.queueKey = queueKey;
    this.display = display;
    this.status = status;
  }

  public UUID getId() {
    return id;
  }

  public String getSiteCode() {
    return siteCode;
  }

  public LocalDate getDate() {
    return date;
  }

  public String getPrefix() {
    return prefix;
  }

  public Integer getSequenceNumber() {
    return sequenceNumber;
  }

  public String getQueueKey() {
    return queueKey;
  }

  public String getDisplay() {
    return display;
  }

  public QueueTicketStatus getStatus() {
    return status;
  }

  public Instant getIssuedAt() {
    return issuedAt;
  }

  public Instant getCompletedAt() {
    return completedAt;
  }

  public Instant getCancelledAt() {
    return cancelledAt;
  }

  public void updateId(UUID id) {
    this.id = id;
  }

  public void updateSiteCode(String siteCode) {
    this.siteCode = siteCode;
  }

  public void updateDate(LocalDate date) {
    this.date = date;
  }

  public void updatePrefix(String prefix) {
    this.prefix = prefix;
  }

  public void updateSequenceNumber(Integer sequenceNumber) {
    this.sequenceNumber = sequenceNumber;
  }

  public void updateQueueKey(String queueKey) {
    this.queueKey = queueKey;
  }

  public void updateDisplay(String display) {
    this.display = display;
  }

  public void updateStatus(QueueTicketStatus status) {
    this.status = status;
  }

  public void updateIssuedAt(Instant issuedAt) {
    this.issuedAt = issuedAt;
  }

  public void updateCompletedAt(Instant completedAt) {
    this.completedAt = completedAt;
  }

  public void updateCancelledAt(Instant cancelledAt) {
    this.cancelledAt = cancelledAt;
  }

}
