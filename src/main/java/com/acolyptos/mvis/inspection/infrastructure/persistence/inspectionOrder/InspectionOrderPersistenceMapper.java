package com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder;

import org.springframework.stereotype.Component;

import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrder;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderOwnerDetails;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderTestLimits;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderVehicleDetails;
import com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder.entity.InspectionOrderJpaEntity;
import com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder.entity.InspectionOrderJpaOwnerDetails;
import com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder.entity.InspectionOrderJpaTestLimits;
import com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder.entity.InspectionOrderJpaVehicleDetails;

@Component
public class InspectionOrderPersistenceMapper {

  public InspectionOrderJpaEntity toOrderEntity(InspectionOrder order) {

    InspectionOrderJpaOwnerDetails ownerDetails = new InspectionOrderJpaOwnerDetails(
        order.getOwnerDetails().name(),
        order.getOwnerDetails().address());

    InspectionOrderJpaVehicleDetails vehicleDetails = new InspectionOrderJpaVehicleDetails(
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

    InspectionOrderJpaTestLimits testLimits = new InspectionOrderJpaTestLimits(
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

    // InspectionOrderJpaEntity orderEntity = new InspectionOrderJpaEntity(
    // order.getReferenceCode(),
    // order.getQueueTicket(),
    // order.getTestType(),
    // order.getClassificationType(),
    // order.getCategoryType(),
    // order.getFuelType(),
    // order.getHybridType(),
    // order.getStatus(),
    // order.getOwnerId(),
    // order.getVehicleId(),
    // ownerDetails,
    // vehicleDetails,
    // testLimits);
    //
    // return orderEntity;

    return null;

  }

  public InspectionOrder toOrderDomain(InspectionOrderJpaEntity order) {

    InspectionOrderOwnerDetails ownerDetails = new InspectionOrderOwnerDetails(
        order.getOwnerDetails().getName(),
        order.getOwnerDetails().getAddress());

    InspectionOrderVehicleDetails vehicleDetails = new InspectionOrderVehicleDetails(
        order.getVehicleDetails().getPlateNumber(),
        order.getVehicleDetails().getMvFileNumber(),
        order.getVehicleDetails().getChassisNumber(),
        order.getVehicleDetails().getEngineNumber(),
        order.getVehicleDetails().getBodyType(),
        order.getVehicleDetails().getColor(),
        order.getVehicleDetails().getManufacturer(),
        order.getVehicleDetails().getBrand(),
        order.getVehicleDetails().getModelYear(),
        order.getVehicleDetails().getEngineCapacity(),
        order.getVehicleDetails().getMileage(),
        order.getVehicleDetails().getMaximumTotalWeight(),
        order.getVehicleDetails().getDateFirstRegistration());

    InspectionOrderTestLimits testLimits = new InspectionOrderTestLimits(
        order.getTestLimits().getLightIntensity(),
        order.getTestLimits().getBrakeServiceEff(),
        order.getTestLimits().getBrakeParkingEff(),
        order.getTestLimits().getBrakeServiceDiff(),
        order.getTestLimits().getSideslipDeviation(),
        order.getTestLimits().getSuspensionDeviation(),
        order.getTestLimits().getSpeedDeviation(),
        order.getTestLimits().getSoundLevel(),
        order.getTestLimits().getEmissionHc(),
        order.getTestLimits().getEmissionCo(),
        order.getTestLimits().getOpacityK());

    // InspectionOrder orderDomain = new InspectionOrder(
    // order.getId(),
    // order.getReferenceCode(),
    // order.getQueueTicket(),
    // order.getTestType(),
    // order.getClassificationType(),
    // order.getCategoryType(),
    // order.getFuelType(),
    // order.getHybridType(),
    // order.getStatus(),
    // order.getOwnerId(),
    // order.getVehicleId(),
    // ownerDetails,
    // vehicleDetails,
    // testLimits);
    //
    // orderDomain.updateEncodedAt(order.getEncodedAt());
    // orderDomain.updateUpdatedAt(order.getUpdatedAt());
    // orderDomain.updateCompletedAt(order.getCompletedAt());
    // orderDomain.updateCancelledAt(order.getCancelledAt());

    return null;
  }

}
