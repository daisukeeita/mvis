package com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder.entity;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.annotations.UuidGenerator;
import org.hibernate.type.SqlTypes;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderCategoryType;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderClassificationType;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderFuelType;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderHybridType;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderResult;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderStatus;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderTestType;
import com.acolyptos.mvis.inspection.infrastructure.persistence.queueTicket.entity.QueueTicketEntity;

import jakarta.persistence.Column;
import jakarta.persistence.Embedded;
import jakarta.persistence.Entity;
import jakarta.persistence.EntityListeners;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(schema = "inspection", name = "inspection_orders", uniqueConstraints = {
    @UniqueConstraint(name = "uq_inspection_order_site_date_seq", columnNames = {
        "site_code",
        "reference_date",
        "reference_seq"
    }),
})
@EntityListeners(AuditingEntityListener.class)
public class InspectionOrderJpaEntity {

  @Id
  @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
  private UUID id;

  @Column(name = "site_code", length = 8, nullable = false)
  private String siteCode;

  @Column(name = "reference_date", nullable = false)
  private LocalDate referenceDate;

  @Column(name = "reference_seq", nullable = false)
  private Integer referenceSequence;

  @Column(name = "reference_code", length = 40, unique = true, nullable = false, updatable = false)
  private String referenceCode;

  @OneToOne(fetch = FetchType.LAZY)
  @JoinColumn(name = "queue_ticket_id", referencedColumnName = "id", unique = true, nullable = false)
  private QueueTicketEntity queueTicket;

  @JdbcTypeCode(SqlTypes.NAMED_ENUM)
  @Enumerated(EnumType.STRING)
  @Column(name = "test_type", columnDefinition = "inspection.inspection_order_test_type", nullable = false)
  private InspectionOrderTestType testType;

  @JdbcTypeCode(SqlTypes.NAMED_ENUM)
  @Enumerated(EnumType.STRING)
  @Column(name = "classification_type", columnDefinition = "inspection.inspection_order_classification_type", nullable = false)
  private InspectionOrderClassificationType classificationType;

  @JdbcTypeCode(SqlTypes.NAMED_ENUM)
  @Enumerated(EnumType.STRING)
  @Column(name = "category_type", columnDefinition = "inspection.inspection_order_category_type", nullable = false)
  private InspectionOrderCategoryType categoryType;

  @JdbcTypeCode(SqlTypes.NAMED_ENUM)
  @Enumerated(EnumType.STRING)
  @Column(name = "fuel_type", columnDefinition = "inspection.inspection_order_fuel_type", nullable = false)
  private InspectionOrderFuelType fuelType;

  @JdbcTypeCode(SqlTypes.NAMED_ENUM)
  @Enumerated(EnumType.STRING)
  @Column(name = "hybrid_type", columnDefinition = "inspection.inspection_order_hybrid_type")
  private InspectionOrderHybridType hybridType;

  @JdbcTypeCode(SqlTypes.NAMED_ENUM)
  @Enumerated(EnumType.STRING)
  @Column(name = "status", columnDefinition = "inspection.inspection_order_status", nullable = false)
  private InspectionOrderStatus status = InspectionOrderStatus.REGISTERED;

  @JdbcTypeCode(SqlTypes.NAMED_ENUM)
  @Enumerated(EnumType.STRING)
  @Column(name = "result", columnDefinition = "inspection.inspection_order_result", nullable = false)
  private InspectionOrderResult result = InspectionOrderResult.NOT_TESTED;

  @Column(name = "owner_id", nullable = false)
  private UUID ownerId;

  @JoinColumn(name = "vehicle_id", nullable = false)
  private UUID vehicleId;

  @Embedded
  private InspectionOrderJpaOwnerDetails ownerDetails;

  @Embedded
  private InspectionOrderJpaVehicleDetails vehicleDetails;

  @Embedded
  private InspectionOrderJpaTestLimits testLimits;

  @CreatedDate
  @Column(name = "encoded_at", nullable = false, updatable = false)
  private Instant encodedAt;

  @Column(name = "completed_at")
  private Instant completedAt;

  @Column(name = "cancelled_at")
  private Instant cancelledAt;

  // @CreatedBy
  // @Column(name = "encoded_by", nullable = false, updatable = false)
  // private Long encodedBy;

  protected InspectionOrderJpaEntity() {
  }

  public InspectionOrderJpaEntity(
      String siteCode,
      LocalDate referenceDate,
      Integer referenceSequence,
      String referenceCode,
      QueueTicketEntity queueTicket,
      InspectionOrderTestType testType,
      InspectionOrderClassificationType classificationType,
      InspectionOrderCategoryType categoryType,
      InspectionOrderFuelType fuelType,
      InspectionOrderHybridType hybridType,
      InspectionOrderStatus status,
      UUID ownerId,
      UUID vehicleId,
      InspectionOrderJpaOwnerDetails ownerDetails,
      InspectionOrderJpaVehicleDetails vehicleDetails,
      InspectionOrderJpaTestLimits testLimits) {
    this.siteCode = siteCode;
    this.referenceDate = referenceDate;
    this.referenceSequence = referenceSequence;
    this.referenceCode = referenceCode;
    this.queueTicket = queueTicket;
    this.testType = testType;
    this.classificationType = classificationType;
    this.categoryType = categoryType;
    this.fuelType = fuelType;
    this.hybridType = hybridType;
    this.status = status;
    this.ownerId = ownerId;
    this.vehicleId = vehicleId;
    this.ownerDetails = ownerDetails;
    this.vehicleDetails = vehicleDetails;
    this.testLimits = testLimits;
  }

  public UUID getId() {
    return id;
  }

  public String getSiteCode() {
    return siteCode;
  }

  public LocalDate getReferenceDate() {
    return referenceDate;
  }

  public Integer getReferenceSequence() {
    return referenceSequence;
  }

  public String getReferenceCode() {
    return referenceCode;
  }

  public QueueTicketEntity getQueueTicket() {
    return queueTicket;
  }

  public InspectionOrderTestType getTestType() {
    return testType;
  }

  public InspectionOrderClassificationType getClassificationType() {
    return classificationType;
  }

  public InspectionOrderCategoryType getCategoryType() {
    return categoryType;
  }

  public InspectionOrderFuelType getFuelType() {
    return fuelType;
  }

  public InspectionOrderHybridType getHybridType() {
    return hybridType;
  }

  public InspectionOrderStatus getStatus() {
    return status;
  }

  public InspectionOrderResult getResult() {
    return result;
  }

  public UUID getOwnerId() {
    return ownerId;
  }

  public UUID getVehicleId() {
    return vehicleId;
  }

  public InspectionOrderJpaOwnerDetails getOwnerDetails() {
    return ownerDetails;
  }

  public InspectionOrderJpaVehicleDetails getVehicleDetails() {
    return vehicleDetails;
  }

  public InspectionOrderJpaTestLimits getTestLimits() {
    return testLimits;
  }

  public Instant getEncodedAt() {
    return encodedAt;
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

  public void updateReferenceDate(LocalDate referenceDate) {
    this.referenceDate = referenceDate;
  }

  public void updateReferenceSequence(Integer referenceSequence) {
    this.referenceSequence = referenceSequence;
  }

  public void updateReferenceCode(String referenceCode) {
    this.referenceCode = referenceCode;
  }

  public void updateQueueTicket(QueueTicketEntity queueTicket) {
    this.queueTicket = queueTicket;
  }

  public void updateTestType(InspectionOrderTestType testType) {
    this.testType = testType;
  }

  public void updateClassificationType(InspectionOrderClassificationType classificationType) {
    this.classificationType = classificationType;
  }

  public void updateCategoryType(InspectionOrderCategoryType categoryType) {
    this.categoryType = categoryType;
  }

  public void updateFuelType(InspectionOrderFuelType fuelType) {
    this.fuelType = fuelType;
  }

  public void updateHybridType(InspectionOrderHybridType hybridType) {
    this.hybridType = hybridType;
  }

  public void updateStatus(InspectionOrderStatus status) {
    this.status = status;
  }

  public void updateResult(InspectionOrderResult result) {
    this.result = result;
  }

  public void updateOwnerId(UUID ownerId) {
    this.ownerId = ownerId;
  }

  public void updateVehicleId(UUID vehicleId) {
    this.vehicleId = vehicleId;
  }

  public void updateOwnerDetails(InspectionOrderJpaOwnerDetails ownerDetails) {
    this.ownerDetails = ownerDetails;
  }

  public void updateVehicleDetails(InspectionOrderJpaVehicleDetails vehicleDetails) {
    this.vehicleDetails = vehicleDetails;
  }

  public void updateTestLimits(InspectionOrderJpaTestLimits testLimits) {
    this.testLimits = testLimits;
  }

  public void updateEncodedAt(Instant encodedAt) {
    this.encodedAt = encodedAt;
  }

  public void updateCompletedAt(Instant completedAt) {
    this.completedAt = completedAt;
  }

  public void updateCancelledAt(Instant cancelledAt) {
    this.cancelledAt = cancelledAt;
  }

}
