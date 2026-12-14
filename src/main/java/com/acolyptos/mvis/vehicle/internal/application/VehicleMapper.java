package com.acolyptos.mvis.vehicle.internal.application;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.springframework.stereotype.Component;

import com.acolyptos.mvis.vehicle.access.command.VehicleOwnerCommand;
import com.acolyptos.mvis.vehicle.access.command.VehicleRecordCommand;
import com.acolyptos.mvis.vehicle.access.summary.VehicleOwnerSummary;
import com.acolyptos.mvis.vehicle.access.summary.VehicleRecordSummary;
import com.acolyptos.mvis.vehicle.access.summary.VehicleTestLimitsSummary;
import com.acolyptos.mvis.vehicle.internal.domain.model.vehicleOwner.VehicleOwner;
import com.acolyptos.mvis.vehicle.internal.domain.model.vehicleRecord.VehicleRecord;
import com.acolyptos.mvis.vehicle.internal.infrastructure.externalApi.response.ExternalVehicleRecordInformation;
import com.acolyptos.mvis.vehicle.internal.infrastructure.externalApi.response.ExternalVehicleRecordResponse;
import com.acolyptos.mvis.vehicle.internal.infrastructure.externalApi.response.ExternalVehicleRecordTestLimits;
import com.acolyptos.mvis.vehicle.internal.presentation.lookup.response.VehicleLookupOtherDetails;
import com.acolyptos.mvis.vehicle.internal.presentation.lookup.response.VehicleLookupResponse;
import com.acolyptos.mvis.vehicle.internal.presentation.lookup.response.VehicleLookupTestLimits;

@Component
public class VehicleMapper {

  public VehicleLookupResponse toVehicleLookupResponse(ExternalVehicleRecordResponse response) {

    ExternalVehicleRecordInformation externalVehicleInformation = response.vehicleInformation();
    ExternalVehicleRecordTestLimits externalTestLimits = response.testLimits();

    String circulationDate = toDateString(externalVehicleInformation.circulationDate());

    String dateFirstRegistration = toDateString(externalVehicleInformation.dateFirstRegistration());

    String equivalentInertia = integerToString(externalVehicleInformation.equivalentInertia());

    String numberOrAxes = integerToString(externalVehicleInformation.numberOfAxes());

    String engineCapacity = integerToString(externalVehicleInformation.engineCapacity());

    String mileage = integerToString(externalVehicleInformation.mileage());

    String maximumTotalWeight = integerToString(externalVehicleInformation.maximumTotalWeight());

    VehicleLookupTestLimits lookupTestLimits = new VehicleLookupTestLimits(
        externalTestLimits.lightIntensity(),
        externalTestLimits.brakeServiceEff(),
        externalTestLimits.brakeParkingEff(),
        externalTestLimits.brakeServiceDiff(),
        externalTestLimits.sideslipDeviation(),
        externalTestLimits.suspensionDeviation(),
        externalTestLimits.speedDeviation(),
        externalTestLimits.soundLevel(),
        externalTestLimits.emissionHc(),
        externalTestLimits.emissionCo(),
        externalTestLimits.opacityK());

    VehicleLookupOtherDetails lookupOtherDetails = new VehicleLookupOtherDetails(
        externalVehicleInformation.category(),
        externalVehicleInformation.historicVehicle(),
        equivalentInertia,
        circulationDate,
        externalVehicleInformation.tractionType(),
        numberOrAxes,
        externalVehicleInformation.vin(),
        externalVehicleInformation.turbo(),
        externalVehicleInformation.presenceOfCatalyticConverter());

    return new VehicleLookupResponse(
        externalVehicleInformation.fuelType(),
        externalVehicleInformation.modelYear(),
        engineCapacity,
        externalVehicleInformation.categoryType(),
        externalVehicleInformation.chassis(),
        externalVehicleInformation.engine(),
        externalVehicleInformation.mvFileNo(),
        externalVehicleInformation.color(),
        externalVehicleInformation.licensePlate(),
        externalVehicleInformation.manufacturer(),
        externalVehicleInformation.brand(),
        mileage,
        maximumTotalWeight,
        dateFirstRegistration,
        lookupTestLimits,
        lookupOtherDetails);

  }

  public VehicleOwner ownerCommandToDomain(VehicleOwnerCommand ownerCommand) {
    return new VehicleOwner(ownerCommand.name(), ownerCommand.address());
  }

  public VehicleRecord vehicleCommandToDomain(
      VehicleRecordCommand vehicleCommand, VehicleOwner ownerDomain) {

    Integer modelYear = stringToInteger(vehicleCommand.modelYear());
    Integer engineCapacity = stringToInteger(vehicleCommand.engineCapacity());
    Integer mileage = stringToInteger(vehicleCommand.mileage());
    Integer maximumTotalWeight = stringToInteger(vehicleCommand.maximumTotalWeight());

    Integer equivalentInertia = stringToInteger(vehicleCommand.otherDetails().equivalentInertia());
    Integer numberOfAxes = stringToInteger(vehicleCommand.otherDetails().numberOfAxes());

    LocalDate dateFirstRegistration = LocalDate.parse(vehicleCommand.dateFirstRegistration());

    LocalDate circulationDate = LocalDate.parse(vehicleCommand.otherDetails().circulationDate());

    VehicleRecord vehicleDomain = new VehicleRecord(
        vehicleCommand.fuelType(),
        vehicleCommand.hybridType(),
        modelYear,
        engineCapacity,
        vehicleCommand.categoryType(),
        vehicleCommand.chassisNumber(),
        vehicleCommand.engineNumber(),
        vehicleCommand.mvFileNumber(),
        vehicleCommand.plateNumber(),
        vehicleCommand.color(),
        vehicleCommand.manufacturer(),
        vehicleCommand.brand(),
        mileage,
        maximumTotalWeight,
        dateFirstRegistration);

    vehicleDomain.assignOwner(
        ownerDomain.getId(),
        ownerDomain.getName(),
        ownerDomain.getAddress());

    vehicleDomain.assignTestLimits(
        vehicleCommand.testLimits().lightIntensity(),
        vehicleCommand.testLimits().brakeServiceEff(),
        vehicleCommand.testLimits().brakeParkingEff(),
        vehicleCommand.testLimits().brakeServiceDiff(),
        vehicleCommand.testLimits().sideslipDeviation(),
        vehicleCommand.testLimits().suspensionDeviation(),
        vehicleCommand.testLimits().speedDeviation(),
        vehicleCommand.testLimits().soundLevel(),
        vehicleCommand.testLimits().emissionHc(),
        vehicleCommand.testLimits().emissionCo(),
        vehicleCommand.testLimits().opacityK());

    vehicleDomain.assignOtherDetails(
        vehicleCommand.otherDetails().category(),
        vehicleCommand.otherDetails().historicVehicle(),
        equivalentInertia,
        circulationDate,
        vehicleCommand.otherDetails().tractionType(),
        numberOfAxes,
        vehicleCommand.otherDetails().vin(),
        vehicleCommand.otherDetails().turbo(),
        vehicleCommand.otherDetails().presenceOfCatalyticConverter());

    return vehicleDomain;
  }

  public VehicleRecordSummary vehicleDomainToSummary(VehicleRecord vehicle) {
    VehicleOwnerSummary ownerSummary = new VehicleOwnerSummary(
        vehicle.getOwner().getId(),
        vehicle.getOwner().getName(),
        vehicle.getOwner().getAddress());

    VehicleTestLimitsSummary testLimitsSummary = new VehicleTestLimitsSummary(
        vehicle.getTestLimits().getLightIntensity(),
        vehicle.getTestLimits().getBrakeServiceEff(),
        vehicle.getTestLimits().getBrakeParkingEff(),
        vehicle.getTestLimits().getBrakeServiceDiff(),
        vehicle.getTestLimits().getSideslipDeviation(),
        vehicle.getTestLimits().getSuspensionDeviation(),
        vehicle.getTestLimits().getSpeedDeviation(),
        vehicle.getTestLimits().getSoundLevel(),
        vehicle.getTestLimits().getEmissionHc(),
        vehicle.getTestLimits().getEmissionCo(),
        vehicle.getTestLimits().getOpacityK());

    VehicleRecordSummary vehicleSummary = new VehicleRecordSummary(
        vehicle.getId(),
        vehicle.getPlateNumber(),
        vehicle.getMvFileNumber(),
        vehicle.getChassisNumber(),
        vehicle.getEngineNumber(),
        vehicle.getCategoryType(),
        vehicle.getColor(),
        vehicle.getManufacturer(),
        vehicle.getBrand(),
        vehicle.getModelYear(),
        vehicle.getEngineCapacity(),
        vehicle.getMileage(),
        vehicle.getMaximumTotalWeight(),
        vehicle.getDateFirstRegistration(),
        ownerSummary,
        testLimitsSummary);

    return vehicleSummary;
  }

  private String toDateString(String date) {
    return LocalDateTime
        .parse(date)
        .toLocalDate()
        .toString();
  }

  private String integerToString(Integer value) {
    return value != null
        ? String.valueOf(value)
        : null;
  }

  private Integer stringToInteger(String value) {
    return value != null
        ? Integer.valueOf(value)
        : null;
  }
}
