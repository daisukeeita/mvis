package com.acolyptos.mvis.inspection.domain.model.inspectionOrder;

import java.time.Instant;
import java.time.LocalDate;
import java.util.UUID;

import com.acolyptos.mvis.inspection.domain.model.queueTicket.QueueTicket;

public class InspectionOrder {

  private UUID id;
  private String siteCode;
  private LocalDate referenceDate;
  private Integer referenceSequence;
  private String referenceCode;
  private QueueTicket queueTicket;
  private InspectionOrderTestType testType;
  private InspectionOrderClassificationType classificationType;
  private InspectionOrderCategoryType categoryType;
  private InspectionOrderFuelType fuelType;
  private InspectionOrderHybridType hybridType;
  private InspectionOrderStatus status = InspectionOrderStatus.REGISTERED;
  private InspectionOrderResult result = InspectionOrderResult.NOT_TESTED;
  private UUID ownerId;
  private UUID vehicleId;
  private InspectionOrderOwnerDetails ownerDetails;
  private InspectionOrderVehicleDetails vehicleDetails;
  private InspectionOrderTestLimits testLimits;
  private Instant encodedAt;
  private Instant completedAt;
  private Instant cancelledAt;

  // @CreatedBy
  // @Column(name = "encoded_by", nullable = false, updatable = false)
  // private Long encodedBy;

  // @LastModifiedBy
  // @Column(name = "updated_by", nullable = false, updatable = true)
  // private Long updatedBy;
  // @CreatedBy
  // @Column(name = "encoded_by", nullable = false, updatable = false)
  // private Long encodedBy;

  // @LastModifiedBy
  // @Column(name = "updated_by", nullable = false, updatable = true)
  // private Long updatedBy;

  protected InspectionOrder() {
  }

  public InspectionOrder(
      String siteCode,
      LocalDate referenceDate,
      Integer referenceSequence,
      String referenceCode,
      QueueTicket queueTicket,
      InspectionOrderTestType testType,
      InspectionOrderClassificationType classificationType,
      InspectionOrderCategoryType categoryType,
      InspectionOrderFuelType fuelType,
      InspectionOrderHybridType hybridType,
      InspectionOrderStatus status,
      UUID ownerId,
      UUID vehicleId,
      InspectionOrderOwnerDetails ownerDetails,
      InspectionOrderVehicleDetails vehicleDetails,
      InspectionOrderTestLimits testLimits) {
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

  public QueueTicket getQueueTicket() {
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

  public InspectionOrderOwnerDetails getOwnerDetails() {
    return ownerDetails;
  }

  public InspectionOrderVehicleDetails getVehicleDetails() {
    return vehicleDetails;
  }

  public InspectionOrderTestLimits getTestLimits() {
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

  public void updateQueueTicket(QueueTicket queueTicket) {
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

  public void updateOwnerDetails(InspectionOrderOwnerDetails ownerDetails) {
    this.ownerDetails = ownerDetails;
  }

  public void updateVehicleDetails(InspectionOrderVehicleDetails vehicleDetails) {
    this.vehicleDetails = vehicleDetails;
  }

  public void updateTestLimits(InspectionOrderTestLimits testLimits) {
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
