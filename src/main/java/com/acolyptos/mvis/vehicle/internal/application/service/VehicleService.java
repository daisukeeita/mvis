package com.acolyptos.mvis.vehicle.internal.application.service;

import java.util.UUID;

import org.hibernate.exception.ConstraintViolationException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.client.ResourceAccessException;

import com.acolyptos.mvis.vehicle.access.VehicleApi;
import com.acolyptos.mvis.vehicle.access.command.VehicleOwnerCommand;
import com.acolyptos.mvis.vehicle.access.command.VehicleRecordCommand;
import com.acolyptos.mvis.vehicle.access.summary.VehicleRecordSummary;
import com.acolyptos.mvis.vehicle.internal.application.VehicleMapper;
import com.acolyptos.mvis.vehicle.internal.domain.exception.ExternalApiServiceUnavailableException;
import com.acolyptos.mvis.vehicle.internal.domain.model.vehicleOwner.VehicleOwner;
import com.acolyptos.mvis.vehicle.internal.domain.model.vehicleRecord.VehicleRecord;
import com.acolyptos.mvis.vehicle.internal.domain.repository.VehicleOwnerRepositoryInterface;
import com.acolyptos.mvis.vehicle.internal.domain.repository.VehicleRecordRepositoryInterface;
import com.acolyptos.mvis.vehicle.internal.infrastructure.externalApi.ThirdPartyApi;
import com.acolyptos.mvis.vehicle.internal.infrastructure.externalApi.response.ExternalVehicleRecordResponse;
import com.acolyptos.mvis.vehicle.internal.presentation.lookup.request.VehicleLookupRequest;
import com.acolyptos.mvis.vehicle.internal.presentation.lookup.response.VehicleLookupResponse;

import jakarta.persistence.EntityExistsException;
import jakarta.persistence.EntityNotFoundException;

@Service
public class VehicleService implements VehicleApi {

  private final static Logger LOGGER = LoggerFactory.getLogger(VehicleService.class);

  private final ThirdPartyApi thirdPartyApi;
  private final VehicleMapper vehicleMapper;
  private final VehicleOwnerRepositoryInterface vehicleOwnerRepositoryInterface;

  private final VehicleRecordRepositoryInterface vehicleRecordRepositoryInterface;

  public VehicleService(
      ThirdPartyApi thirdPartyApi,
      VehicleMapper vehicleMapper,
      VehicleOwnerRepositoryInterface vehicleOwnerRepositoryInterface,
      VehicleRecordRepositoryInterface vehicleRecordRepositoryInterface) {
    this.thirdPartyApi = thirdPartyApi;
    this.vehicleMapper = vehicleMapper;
    this.vehicleOwnerRepositoryInterface = vehicleOwnerRepositoryInterface;
    this.vehicleRecordRepositoryInterface = vehicleRecordRepositoryInterface;
  }

  @Override
  public VehicleLookupResponse lookupVehicle(VehicleLookupRequest requestBody) {

    LOGGER.info("Retrieving vehicle records for: {}", requestBody);

    try {
      ExternalVehicleRecordResponse externalVehicleRecordResponse = thirdPartyApi.lookupVehicle(requestBody);

      VehicleLookupResponse vehicleLookupResponse = vehicleMapper.toVehicleLookupResponse(
          externalVehicleRecordResponse);

      LOGGER.info("Successfully retrieved vehicle record for: {}", vehicleLookupResponse.licensePlate());

      return vehicleLookupResponse;

    } catch (ResourceAccessException exception) {
      throw new ExternalApiServiceUnavailableException(
          "The LTMS service is currently unreachable. Please try again later.");
    }

  }

  @Override
  @Transactional
  public VehicleRecordSummary encodeVehicle(VehicleRecordCommand vehicle) {
    // TODO: Check the vehicle record if it exists. If it is, retrieve it, then
    // compare the details if match.
    // TODO: If it matches, map the retrieved vehicle to Summary Record. If it
    // doesn't match, update the details.
    // TODO: If it doesn't exist, save the details, retrieve the saved details, then
    // map it to Summary Record.

    try {
      VehicleOwner owner = encodeOwner(vehicle.ownerDetails());

      VehicleRecord createdVehicle = vehicleMapper
          .vehicleCommandToDomain(vehicle, owner);

      VehicleRecord savedVehicle = vehicleRecordRepositoryInterface.save(createdVehicle);

      VehicleRecordSummary summarizedVehicle = vehicleMapper.vehicleDomainToSummary(savedVehicle);

      return summarizedVehicle;

    } catch (DataIntegrityViolationException exception) {

      if (exception.getCause() instanceof ConstraintViolationException cve &&
          "vehicles_chassis_number_key".equals(cve.getConstraintName())) {
        throw new EntityExistsException(
            "Chassis number: " + "'" + vehicle.chassisNumber() + "'" + " is already registered.");
      }

      if (exception.getCause() instanceof ConstraintViolationException cve &&
          "vehicles_engine_number_key".equals(cve.getConstraintName())) {
        throw new EntityExistsException(
            "Engine number: " + "'" + vehicle.engineNumber() + "'" + " is already registered.");
      }

      if (exception.getCause() instanceof ConstraintViolationException cve &&
          "vehicles_mv_file_number_key".equals(cve.getConstraintName())) {
        throw new EntityExistsException(
            "Engine number: " + "'" + vehicle.mvFileNumber() + "'" + " is already registered.");
      }

      if (exception.getCause() instanceof ConstraintViolationException cve &&
          "vehicles_plate_number_key".equals(cve.getConstraintName())) {
        throw new EntityExistsException(
            "Plate number: " + "'" + vehicle.plateNumber() + "'" + " is already registered.");
      }

      throw exception;
    }

  }

  @Override
  @Transactional(readOnly = true)
  public VehicleRecordSummary retrieveVehicle(UUID id) {
    VehicleRecord vehicle = vehicleRecordRepositoryInterface.findById(id)
        .orElseThrow(
            () -> new EntityNotFoundException(
                "Vehicle Record not found in the database."));

    VehicleRecordSummary summarizedVehicle = vehicleMapper.vehicleDomainToSummary(vehicle);

    return summarizedVehicle;
  }

  private VehicleOwner encodeOwner(VehicleOwnerCommand owner) {
    VehicleOwner createdOwner = vehicleMapper.ownerCommandToDomain(owner);

    VehicleOwner retrievedOwner = vehicleOwnerRepositoryInterface
        .findByName(owner.name())
        .orElseGet(() -> vehicleOwnerRepositoryInterface.save(createdOwner));

    return retrievedOwner;
  }
}
