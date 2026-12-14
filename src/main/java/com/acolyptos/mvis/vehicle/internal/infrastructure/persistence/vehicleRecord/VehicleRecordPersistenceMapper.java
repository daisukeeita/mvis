package com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleRecord;

import org.springframework.stereotype.Component;

import com.acolyptos.mvis.vehicle.internal.domain.model.vehicleOwner.VehicleOwner;
import com.acolyptos.mvis.vehicle.internal.domain.model.vehicleRecord.VehicleRecord;
import com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleOwner.VehicleOwnerPersistenceMapper;
import com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleOwner.entity.VehicleOwnerJpaEntity;
import com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleRecord.entity.VehicleRecordJpaEntity;

@Component
public class VehicleRecordPersistenceMapper {

  private VehicleOwnerPersistenceMapper ownerPersistenceMapper;

  public VehicleRecordPersistenceMapper(VehicleOwnerPersistenceMapper ownerPersistenceMapper) {
    this.ownerPersistenceMapper = ownerPersistenceMapper;
  }

  public VehicleRecordJpaEntity toEntity(VehicleRecord vehicle, VehicleOwnerJpaEntity ownerEntity) {

    VehicleRecordJpaEntity vehicleEntity = new VehicleRecordJpaEntity(
        vehicle.getFuelType(),
        vehicle.getHybridType(),
        vehicle.getModelYear(),
        vehicle.getEngineCapacity(),
        vehicle.getCategoryType(),
        vehicle.getChassisNumber(),
        vehicle.getEngineNumber(),
        vehicle.getMvFileNumber(),
        vehicle.getPlateNumber(),
        vehicle.getColor(),
        vehicle.getManufacturer(),
        vehicle.getBrand(),
        vehicle.getMileage(),
        vehicle.getMaximumTotalWeight(),
        vehicle.getDateFirstRegistration());

    vehicleEntity.assignOwner(
        ownerEntity.getId(),
        ownerEntity.getName(),
        ownerEntity.getAddress());

    vehicleEntity.assignTestLimits(
        vehicle.getTestLimits().getLightIntensity(),
        vehicle.getTestLimits().getBrakeServiceEff(),
        vehicle.getTestLimits().getBrakeParkingEff(),
        vehicle.getTestLimits().getBrakeServiceEff(),
        vehicle.getTestLimits().getSideslipDeviation(),
        vehicle.getTestLimits().getSuspensionDeviation(),
        vehicle.getTestLimits().getSpeedDeviation(),
        vehicle.getTestLimits().getSoundLevel(),
        vehicle.getTestLimits().getEmissionHc(),
        vehicle.getTestLimits().getEmissionCo(),
        vehicle.getTestLimits().getOpacityK());

    vehicleEntity.assignOtherDetails(
        vehicle.getOtherDetails().getCategory(),
        vehicle.getOtherDetails().getHistoricVehicle(),
        vehicle.getOtherDetails().getEquivalentInertia(),
        vehicle.getOtherDetails().getCirculationDate(),
        vehicle.getOtherDetails().getTractionType(),
        vehicle.getOtherDetails().getNumberOfAxes(),
        vehicle.getOtherDetails().getVin(),
        vehicle.getOtherDetails().getTurbo(),
        vehicle.getOtherDetails().getPresenceOfCatalyticConverter());

    return vehicleEntity;
  }

  public VehicleRecord toDomain(VehicleRecordJpaEntity vehicle) {

    VehicleOwner ownerDomain = ownerPersistenceMapper.toDomain(
        vehicle.getOwner());

    VehicleRecord vehicleDomain = new VehicleRecord(
        vehicle.getId(),
        vehicle.getFuelType(),
        vehicle.getHybridType(),
        vehicle.getModelYear(),
        vehicle.getEngineCapacity(),
        vehicle.getCategoryType(),
        vehicle.getChassisNumber(),
        vehicle.getEngineNumber(),
        vehicle.getMvFileNumber(),
        vehicle.getPlateNumber(),
        vehicle.getColor(),
        vehicle.getManufacturer(),
        vehicle.getBrand(),
        vehicle.getMileage(),
        vehicle.getMaximumTotalWeight(),
        vehicle.getDateFirstRegistration());

    vehicleDomain.assignOwner(
        ownerDomain.getId(),
        ownerDomain.getName(),
        ownerDomain.getAddress());

    vehicleDomain.assignTestLimits(
        vehicle.getTestLimits().getLightIntensity(),
        vehicle.getTestLimits().getBrakeServiceEff(),
        vehicle.getTestLimits().getBrakeParkingEff(),
        vehicle.getTestLimits().getBrakeServiceEff(),
        vehicle.getTestLimits().getSideslipDeviation(),
        vehicle.getTestLimits().getSuspensionDeviation(),
        vehicle.getTestLimits().getSpeedDeviation(),
        vehicle.getTestLimits().getSoundLevel(),
        vehicle.getTestLimits().getEmissionHc(),
        vehicle.getTestLimits().getEmissionCo(),
        vehicle.getTestLimits().getOpacityK());

    vehicleDomain.assignOtherDetails(vehicle.getOtherDetails().getCategory(),
        vehicle.getOtherDetails().getHistoricVehicle(),
        vehicle.getOtherDetails().getEquivalentInertia(),
        vehicle.getOtherDetails().getCirculationDate(),
        vehicle.getOtherDetails().getTractionType(),
        vehicle.getOtherDetails().getNumberOfAxes(),
        vehicle.getOtherDetails().getVin(),
        vehicle.getOtherDetails().getTurbo(),
        vehicle.getOtherDetails().getPresenceOfCatalyticConverter());

    return vehicleDomain;
  }
}
