package com.acolyptos.mvis.inspection.application.service;

import java.time.format.DateTimeFormatter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.acolyptos.mvis.generator.access.GeneratorApi;
import com.acolyptos.mvis.generator.access.MvirNumber;
import com.acolyptos.mvis.inspection.application.InspectionOrderMapper;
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
import com.acolyptos.mvis.inspection.domain.model.queueTicket.QueueTicket;
import com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder.InspectionOrderPersistenceAdapter;
import com.acolyptos.mvis.inspection.presentation.inspectionOrder.create.CreateInspectionOrderRequest;
import com.acolyptos.mvis.inspection.presentation.inspectionOrder.response.InspectionOrderResponse;
import com.acolyptos.mvis.inspection.presentation.inspectionOrder.response.InspectionOrderTestLimitsResponse;
import com.acolyptos.mvis.inspection.presentation.inspectionOrder.response.InspectionOrderVehicleDetailsResponse;
import com.acolyptos.mvis.shared.AppTime;
import com.acolyptos.mvis.vehicle.access.VehicleApi;
import com.acolyptos.mvis.vehicle.access.command.VehicleRecordCommand;
import com.acolyptos.mvis.vehicle.access.summary.VehicleRecordSummary;

@Service
public class InspectionService {

  private final static Logger LOGGER = LoggerFactory.getLogger(InspectionService.class);

  private final VehicleApi vehicleApi;
  private final GeneratorApi generatorApi;
  private final QueueTicketService queueTicketService;
  private final InspectionOrderMapper inspectionOrderMapper;
  private final InspectionOrderPersistenceAdapter inspectionOrderPersistenceAdapter;

  public InspectionService(
      VehicleApi vehicleApi,
      GeneratorApi generatorApi,
      QueueTicketService queueTicketService,
      InspectionOrderMapper inspectionOrderMapper,
      InspectionOrderPersistenceAdapter inspectionOrderPersistenceAdapter) {
    this.vehicleApi = vehicleApi;
    this.generatorApi = generatorApi;
    this.queueTicketService = queueTicketService;
    this.inspectionOrderMapper = inspectionOrderMapper;
    this.inspectionOrderPersistenceAdapter = inspectionOrderPersistenceAdapter;
  }

  @Transactional
  public InspectionOrderResponse createInspectionOrder(
      CreateInspectionOrderRequest request,
      String siteCode,
      String prefix) {

    MvirNumber referenceCode = generatorApi.nextMvir(siteCode);

    QueueTicket queueTicket = queueTicketService.createTicket(siteCode, prefix);

    LOGGER.info("Generating inspection order for: {} - {}",
        request.vehicleRecord().vehicleOwner().name(),
        request.vehicleRecord().plateNumber());

    InspectionOrderStatus status = InspectionOrderStatus.REGISTERED;
    InspectionOrderTestType testType = InspectionOrderTestType.valueOf(request.testType());
    InspectionOrderCategoryType categoryType = InspectionOrderCategoryType
        .valueOf(request.categoryType());
    InspectionOrderClassificationType classificationType = InspectionOrderClassificationType
        .valueOf(request.classificationType());
    InspectionOrderFuelType fuelType = InspectionOrderFuelType.valueOf(request.fuelType());
    InspectionOrderHybridType hybridType = fuelType.name() == "HYBRID"
        ? InspectionOrderHybridType.valueOf(request.hybridType())
        : null;

    LOGGER.info("Mapping order request to vehicle details.");

    VehicleRecordCommand vehicleRecordCommand = inspectionOrderMapper
        .toVehicleCommand(
            request.vehicleRecord(),
            fuelType.name(),
            hybridType != null ? hybridType.name() : null);

    VehicleRecordSummary vehicleSummary = vehicleApi.encodeVehicle(vehicleRecordCommand);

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

    InspectionOrder createdOrder = new InspectionOrder(
        referenceCode.siteCode(),
        referenceCode.date(),
        referenceCode.seq(),
        referenceCode.value(),
        queueTicket, testType, classificationType, categoryType, fuelType, hybridType, status,
        vehicleSummary.ownerDetails().id(),
        vehicleSummary.id(),
        ownerDetails,
        vehicleDetails,
        testLimits);

    InspectionOrder savedOrder = inspectionOrderPersistenceAdapter.save(createdOrder);

    String encodedAt = savedOrder.getEncodedAt()
        .atZone(AppTime.MANILA_TIME)
        .toOffsetDateTime()
        .format(DateTimeFormatter.RFC_1123_DATE_TIME);

    String completedAt = savedOrder.getCompletedAt() != null
        ? savedOrder.getCompletedAt()
            .atZone(AppTime.MANILA_TIME)
            .toOffsetDateTime()
            .format(DateTimeFormatter.RFC_1123_DATE_TIME)
        : null;

    String cancelledAt = savedOrder.getCancelledAt() != null
        ? savedOrder.getCancelledAt()
            .atZone(AppTime.MANILA_TIME)
            .toOffsetDateTime()
            .format(DateTimeFormatter.RFC_1123_DATE_TIME)
        : null;

    InspectionOrderVehicleDetailsResponse vehicleDetailsResponse = new InspectionOrderVehicleDetailsResponse(
        savedOrder.getVehicleDetails().plateNumber(),
        savedOrder.getVehicleDetails().mvFileNumber(),
        savedOrder.getVehicleDetails().engineNumber(),
        savedOrder.getVehicleDetails().chassisNumber(),
        savedOrder.getVehicleDetails().manufacturer(),
        savedOrder.getVehicleDetails().brand(),
        savedOrder.getVehicleDetails().bodyType(),
        savedOrder.getVehicleDetails().color(),
        savedOrder.getVehicleDetails().modelYear(),
        savedOrder.getVehicleDetails().engineCapacity(),
        savedOrder.getVehicleDetails().mileage(),
        savedOrder.getVehicleDetails().maximumTotalWeight(),
        savedOrder.getVehicleDetails().dateFirstRegistration());

    InspectionOrderTestLimitsResponse testLimitsResponse = new InspectionOrderTestLimitsResponse(
        savedOrder.getTestLimits().lightIntensity(),
        savedOrder.getTestLimits().brakeServiceEff(),
        savedOrder.getTestLimits().brakeParkingEff(),
        savedOrder.getTestLimits().brakeServiceDiff(),
        savedOrder.getTestLimits().sideslipDeviation(),
        savedOrder.getTestLimits().suspensionDeviation(),
        savedOrder.getTestLimits().speedDeviation(),
        savedOrder.getTestLimits().soundLevel(),
        savedOrder.getTestLimits().emissionHc(),
        savedOrder.getTestLimits().emissionCo(),
        savedOrder.getTestLimits().opacityK());

    InspectionOrderResponse orderResponse = new InspectionOrderResponse(
        savedOrder.getReferenceCode(),
        savedOrder.getQueueTicket().getDisplay(),
        savedOrder.getQueueTicket().getStatus().name(),
        savedOrder.getTestType().name(),
        savedOrder.getClassificationType().name(),
        savedOrder.getCategoryType().name(),
        savedOrder.getFuelType().name(),
        savedOrder.getHybridType() != null
            ? savedOrder.getHybridType().name()
            : null,
        savedOrder.getStatus().name(),
        savedOrder.getResult().name(),
        savedOrder.getOwnerDetails().name(),
        savedOrder.getOwnerDetails().address(),
        vehicleDetailsResponse,
        testLimitsResponse,
        encodedAt,
        completedAt,
        cancelledAt);

    LOGGER.info("Successfully generated Inspection Order for: {} - {}",
        orderResponse.ownerName(),
        orderResponse.vehicleDetails().plateNumber());

    return orderResponse;
  }
}
