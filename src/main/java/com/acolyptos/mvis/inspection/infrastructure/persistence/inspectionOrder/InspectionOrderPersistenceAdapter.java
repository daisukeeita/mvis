package com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder;

import org.springframework.stereotype.Repository;

import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrder;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderOwnerDetails;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderTestLimits;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderVehicleDetails;
import com.acolyptos.mvis.inspection.domain.model.queueTicket.QueueTicket;
import com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder.entity.InspectionOrderJpaEntity;
import com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder.entity.InspectionOrderJpaOwnerDetails;
import com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder.entity.InspectionOrderJpaTestLimits;
import com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder.entity.InspectionOrderJpaVehicleDetails;
import com.acolyptos.mvis.inspection.infrastructure.persistence.queueTicket.QueueTicketJpaRepository;
import com.acolyptos.mvis.inspection.infrastructure.persistence.queueTicket.entity.QueueTicketEntity;

@Repository
public class InspectionOrderPersistenceAdapter {

  private final InspectionOrderJpaRepository inspectionOrderJpaRepository;
  private final QueueTicketJpaRepository queueTicketJpaRepository;

  public InspectionOrderPersistenceAdapter(
      InspectionOrderJpaRepository inspectionOrderJpaRepository,
      QueueTicketJpaRepository queueTicketJpaRepository) {
    this.inspectionOrderJpaRepository = inspectionOrderJpaRepository;
    this.queueTicketJpaRepository = queueTicketJpaRepository;
  }

  public InspectionOrder save(InspectionOrder order) {
    InspectionOrderJpaOwnerDetails ownerEntity = new InspectionOrderJpaOwnerDetails(
        order.getOwnerDetails().name(),
        order.getOwnerDetails().address());

    InspectionOrderJpaVehicleDetails vehicleEntity = new InspectionOrderJpaVehicleDetails(
        order.getVehicleDetails().plateNumber(),
        order.getVehicleDetails().mvFileNumber(),
        order.getVehicleDetails().chassisNumber(),
        order.getVehicleDetails().engineNumber(),
        order.getVehicleDetails().bodyType(),
        order.getVehicleDetails().color(),
        order.getVehicleDetails().manufacturer(),
        order.getVehicleDetails().brand(),
        order.getVehicleDetails().modelYear(),
        order.getVehicleDetails().engineCapacity(),
        order.getVehicleDetails().mileage(),
        order.getVehicleDetails().maximumTotalWeight(),
        order.getVehicleDetails().dateFirstRegistration());

    InspectionOrderJpaTestLimits testLimitsEntity = new InspectionOrderJpaTestLimits(
        order.getTestLimits().lightIntensity(),
        order.getTestLimits().brakeServiceEff(),
        order.getTestLimits().brakeParkingEff(),
        order.getTestLimits().brakeServiceDiff(),
        order.getTestLimits().sideslipDeviation(),
        order.getTestLimits().suspensionDeviation(),
        order.getTestLimits().speedDeviation(),
        order.getTestLimits().soundLevel(),
        order.getTestLimits().emissionHc(),
        order.getTestLimits().emissionCo(),
        order.getTestLimits().opacityK());

    QueueTicketEntity ticketEntity = queueTicketJpaRepository.getReferenceById(
        order.getQueueTicket().getId());

    InspectionOrderJpaEntity orderEntity = new InspectionOrderJpaEntity(
        order.getSiteCode(),
        order.getReferenceDate(),
        order.getReferenceSequence(),
        order.getReferenceCode(),
        ticketEntity,
        order.getTestType(),
        order.getClassificationType(),
        order.getCategoryType(),
        order.getFuelType(),
        order.getHybridType(),
        order.getStatus(),
        order.getOwnerId(),
        order.getVehicleId(),
        ownerEntity,
        vehicleEntity,
        testLimitsEntity);

    InspectionOrderJpaEntity savedEntity = inspectionOrderJpaRepository
        .saveAndFlush(orderEntity);

    InspectionOrderOwnerDetails ownerDetails = new InspectionOrderOwnerDetails(
        savedEntity.getOwnerDetails().getName(),
        savedEntity.getOwnerDetails().getAddress());

    InspectionOrderVehicleDetails vehicleDetails = new InspectionOrderVehicleDetails(
        savedEntity.getVehicleDetails().getPlateNumber(),
        savedEntity.getVehicleDetails().getMvFileNumber(),
        savedEntity.getVehicleDetails().getChassisNumber(),
        savedEntity.getVehicleDetails().getEngineNumber(),
        savedEntity.getVehicleDetails().getBodyType(),
        savedEntity.getVehicleDetails().getColor(),
        savedEntity.getVehicleDetails().getManufacturer(),
        savedEntity.getVehicleDetails().getBrand(),
        savedEntity.getVehicleDetails().getModelYear(),
        savedEntity.getVehicleDetails().getEngineCapacity(),
        savedEntity.getVehicleDetails().getMileage(),
        savedEntity.getVehicleDetails().getMaximumTotalWeight(),
        savedEntity.getVehicleDetails().getDateFirstRegistration());

    InspectionOrderTestLimits testLimits = new InspectionOrderTestLimits(
        savedEntity.getTestLimits().getLightIntensity(),
        savedEntity.getTestLimits().getBrakeServiceEff(),
        savedEntity.getTestLimits().getBrakeParkingEff(),
        savedEntity.getTestLimits().getBrakeServiceDiff(),
        savedEntity.getTestLimits().getSideslipDeviation(),
        savedEntity.getTestLimits().getSuspensionDeviation(),
        savedEntity.getTestLimits().getSpeedDeviation(),
        savedEntity.getTestLimits().getSoundLevel(),
        savedEntity.getTestLimits().getEmissionHc(),
        savedEntity.getTestLimits().getEmissionCo(),
        savedEntity.getTestLimits().getOpacityK());

    QueueTicket ticket = new QueueTicket(
        savedEntity.getQueueTicket().getSiteCode(),
        savedEntity.getQueueTicket().getDate(),
        savedEntity.getQueueTicket().getPrefix(),
        savedEntity.getQueueTicket().getSequenceNumber(),
        savedEntity.getQueueTicket().getQueueKey(),
        savedEntity.getQueueTicket().getDisplay(),
        savedEntity.getQueueTicket().getStatus());
    ticket.updateId(savedEntity.getQueueTicket().getId());
    ticket.updateIssuedAt(savedEntity.getQueueTicket().getIssuedAt());
    ticket.updateCompletedAt(savedEntity.getQueueTicket().getCompletedAt());
    ticket.updateCancelledAt(savedEntity.getQueueTicket().getCancelledAt());

    InspectionOrder inspectionOrder = new InspectionOrder(
        savedEntity.getSiteCode(),
        savedEntity.getReferenceDate(),
        savedEntity.getReferenceSequence(),
        savedEntity.getReferenceCode(),
        ticket,
        savedEntity.getTestType(),
        savedEntity.getClassificationType(),
        savedEntity.getCategoryType(),
        savedEntity.getFuelType(),
        savedEntity.getHybridType(),
        savedEntity.getStatus(),
        savedEntity.getOwnerId(),
        savedEntity.getVehicleId(),
        ownerDetails,
        vehicleDetails,
        testLimits);

    inspectionOrder.updateEncodedAt(savedEntity.getEncodedAt());
    inspectionOrder.updateCompletedAt(savedEntity.getCompletedAt());
    inspectionOrder.updateCancelledAt(savedEntity.getCancelledAt());

    return inspectionOrder;
  }
}
