package com.acolyptos.mvis.inspection.infrastructure.persistence.queueTicket.entity;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.acolyptos.mvis.inspection.domain.model.queueTicket.QueueTicketStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(schema = "operation", name = "queue_ticket", uniqueConstraints = {
    @UniqueConstraint(name = "uq_queue_ticket_seq", columnNames = {
        "site_code",
        "queue_date",
        "prefix",
        "seq_no" }),
    @UniqueConstraint(name = "uq_queue_ticket_site_id", columnNames = {
        "site_id", "id" })
})
@EntityListeners(AuditingEntityListener.class)
public class QueueTicketEntity {

  @Id
  @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
  private UUID id;

  @Column(name = "site_code", length = 10, nullable = false)
  private String siteCode;

  @Column(name = "queue_date", nullable = false)
  private LocalDate date;

  @Column(name = "prefix", length = 1, nullable = false)
  private String prefix;

  @Column(name = "seq_no", nullable = false)
  private Integer sequenceNumber;

  @Column(name = "queue_key", length = 40, unique = true, nullable = false)
  private String queueKey;

  @Column(name = "display", length = 8, nullable = false)
  private String display;

  @JdbcTypeCode(SqlTypes.NAMED_ENUM)
  @Enumerated(EnumType.STRING)
  @Column(name = "status", nullable = false, columnDefinition = "operation.ticket_status")
  private QueueTicketStatus status;

  @CreatedDate
  @Column(name = "issued_at", nullable = false)
  private Instant issuedAt;

  @Column(name = "completed_at")
  private Instant completedAt;

  @Column(name = "cancelled_at")
  private Instant cancelledAt;

  protected QueueTicketEntity() {
  }

  public QueueTicketEntity(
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
