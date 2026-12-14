package com.acolyptos.mvis.inspection.application;

import org.springframework.stereotype.Component;

import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrder;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderCategoryType;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderClassificationType;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderFuelType;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderHybridType;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderOwnerDetails;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderStatus;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderTestLimits;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderTestType;
import com.acolyptos.mvis.inspection.domain.model.inspectionOrder.InspectionOrderVehicleDetails;
import com.acolyptos.mvis.inspection.presentation.inspectionOrder.create.CreateVehicleRecordRequest;
import com.acolyptos.mvis.inspection.presentation.inspectionOrder.response.InspectionOrderResponse;
import com.acolyptos.mvis.inspection.presentation.inspectionOrder.response.InspectionOrderTestLimitsResponse;
import com.acolyptos.mvis.inspection.presentation.inspectionOrder.response.InspectionOrderVehicleDetailsResponse;
import com.acolyptos.mvis.vehicle.access.command.VehicleOtherDetailsCommand;
import com.acolyptos.mvis.vehicle.access.command.VehicleOwnerCommand;
import com.acolyptos.mvis.vehicle.access.command.VehicleRecordCommand;
import com.acolyptos.mvis.vehicle.access.command.VehicleTestLimitsCommand;
import com.acolyptos.mvis.vehicle.access.summary.VehicleRecordSummary;

@Component
public class InspectionOrderMapper {

  public VehicleRecordCommand toVehicleCommand(
      CreateVehicleRecordRequest request,
      String fuelType, String hybridType) {

    VehicleOwnerCommand ownerCommand = new VehicleOwnerCommand(
        request.vehicleOwner().name(),
        request.vehicleOwner().address());

    VehicleOtherDetailsCommand otherDetailsCommand = new VehicleOtherDetailsCommand(
        request.otherDetails().category(),
        request.otherDetails().historicVehicle(),
        request.otherDetails().equivalentInertia(),
        request.otherDetails().circulationDate(),
        request.otherDetails().tractionType(),
        request.otherDetails().numberOfAxes(),
        request.otherDetails().vin(),
        request.otherDetails().turbo(),
        request.otherDetails().presenceOfCatalyticConverter());

    VehicleTestLimitsCommand testLimitsCommand = new VehicleTestLimitsCommand(
        request.testLimits().lightIntensity(),
        request.testLimits().brakeServiceEff(),
        request.testLimits().brakeParkingEff(),
        request.testLimits().brakeServiceDiff(),
        request.testLimits().sideslipDeviation(),
        request.testLimits().suspensionDeviation(),
        request.testLimits().speedDeviation(),
        request.testLimits().soundLevel(),
        request.testLimits().emissionHc(),
        request.testLimits().emissionCo(),
        request.testLimits().opacityK());

    VehicleRecordCommand vehicleCommand = new VehicleRecordCommand(
        fuelType,
        hybridType,
        request.modelYear(),
        request.engineCapacity(),
        request.bodyType(),
        request.chassisNumber(),
        request.engineNumber(),
        request.mvFileNumber(),
        request.plateNumber(),
        request.color(),
        request.manufacturer(),
        request.brand(),
        request.mileage(),
        request.maximumTotalWeight(),
        request.dateFirstRegistration(),
        ownerCommand,
        testLimitsCommand,
        otherDetailsCommand);

    return vehicleCommand;
  }

  public InspectionOrder requestToDomain(
      String referenceCode, String queueNumber, InspectionOrderStatus queueStatus,
      InspectionOrderTestType testType, InspectionOrderClassificationType classificationType,
      InspectionOrderCategoryType categoryType, InspectionOrderFuelType fuelType,
      InspectionOrderHybridType hybridType, VehicleRecordSummary vehicleSummary) {

    InspectionOrderOwnerDetails ownerDetails = new InspectionOrderOwnerDetails(
        vehicleSummary.ownerDetails().name(),
        vehicleSummary.ownerDetails().address());

    InspectionOrderVehicleDetails vehicleDetails = new InspectionOrderVehicleDetails(
        vehicleSummary.plateNumber(),
        vehicleSummary.mvFileNumber(),
        vehicleSummary.chassisNumber(),
        vehicleSummary.engineNumber(),
        vehicleSummary.bodyType(),
        vehicleSummary.color(),
        vehicleSummary.manufacturer(),
        vehicleSummary.brand(),
        vehicleSummary.modelYear(),
        vehicleSummary.engineCapacity(),
        vehicleSummary.mileage(),
        vehicleSummary.maximumTotalWeight(),
        vehicleSummary.dateFirstRegistration());

    InspectionOrderTestLimits testLimits = new InspectionOrderTestLimits(
        vehicleSummary.testLimits().lightIntensity(),
        vehicleSummary.testLimits().brakeServiceEff(),
        vehicleSummary.testLimits().brakeParkingEff(),
        vehicleSummary.testLimits().brakeServiceDiff(),
        vehicleSummary.testLimits().sideslipDeviation(),
        vehicleSummary.testLimits().suspensionDeviation(),
        vehicleSummary.testLimits().speedDeviation(),
        vehicleSummary.testLimits().soundLevel(),
        vehicleSummary.testLimits().emissionHc(),
        vehicleSummary.testLimits().emissionCo(),
        vehicleSummary.testLimits().opacityK());

    // InspectionOrder orderDomain = new InspectionOrder(
    // referenceCode,
    // queueNumber,
    // testType,
    // classificationType,
    // categoryType,
    // fuelType,
    // hybridType,
    // queueStatus,
    // vehicleSummary.ownerDetails().id(),
    // vehicleSummary.id(),
    // ownerDetails,
    // vehicleDetails,
    // testLimits);

    return null;
  }

  public InspectionOrderResponse domainToOrderResponse(
      InspectionOrder order, String encodedAt,
      String completedAt, String cancelledAt) {

    InspectionOrderVehicleDetailsResponse vehicleDetails = new InspectionOrderVehicleDetailsResponse(
        order.getVehicleDetails().plateNumber(),
        order.getVehicleDetails().mvFileNumber(),
        order.getVehicleDetails().engineNumber(),
        order.getVehicleDetails().chassisNumber(),
        order.getVehicleDetails().manufacturer(),
        order.getVehicleDetails().brand(),
        order.getVehicleDetails().bodyType(),
        order.getVehicleDetails().color(),
        order.getVehicleDetails().modelYear(),
        order.getVehicleDetails().engineCapacity() != null
            ? order.getVehicleDetails().engineCapacity()
            : null,
        order.getVehicleDetails().mileage(),
        order.getVehicleDetails().maximumTotalWeight(),
        order.getVehicleDetails().dateFirstRegistration());

    InspectionOrderTestLimitsResponse testLimits = new InspectionOrderTestLimitsResponse(
        order.getTestLimits().lightIntensity(),
        order.getTestLimits().brakeServiceEff(),
        order.getTestLimits().brakeParkingEff(),
        order.getTestLimits().brakeServiceDiff(),
        order.getTestLimits().sideslipDeviation(),
        order.getTestLimits().suspensionDeviation(),
        order.getTestLimits().speedDeviation(),
        order.getTestLimits().soundLevel(),
        order.getTestLimits().emissionHc() != null
            ? order.getTestLimits().emissionHc()
            : null,
        order.getTestLimits().emissionCo() != null
            ? order.getTestLimits().emissionCo()
            : null,
        order.getTestLimits().opacityK() != null
            ? order.getTestLimits().opacityK()
            : null);

    // return new InspectionOrderResponse(
    // order.getReferenceCode(),
    // order.getTestType().name(),
    // order.getClassificationType().name(),
    // order.getCategoryType().name(),
    // order.getFuelType().name(),
    // order.getHybridType() != null ? order.getHybridType().name() : null,
    // order.getStatus().name(),
    // order.getQueueTicket(),
    // order.getOwnerDetails().name(),
    // order.getOwnerDetails().address(),
    // vehicleDetails,
    // testLimits,
    // encodedAt,
    // completedAt,
    // cancelledAt);

    return null;
  }
}
