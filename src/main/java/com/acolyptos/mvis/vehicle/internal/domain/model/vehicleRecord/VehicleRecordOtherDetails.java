package com.acolyptos.mvis.vehicle.internal.domain.model.vehicleRecord;

import java.time.LocalDate;
import java.util.UUID;

public class VehicleRecordOtherDetails {

  private UUID id;
  private String category;
  private String historicVehicle;
  private Integer equivalentInertia;
  private LocalDate circulationDate;
  private String tractionType;
  private Integer numberOfAxes;
  private String vin;
  private String turbo;
  private String presenceOfCatalyticConverter;

  protected VehicleRecordOtherDetails() {
  }

  public VehicleRecordOtherDetails(
      UUID id, String category, String historicVehicle, Integer equivalentInertia,
      LocalDate circulationDate, String tractionType, Integer numberOfAxes,
      String vin, String turbo, String presenceOfCatalyticConverter) {
    this.id = id;
    this.category = category;
    this.historicVehicle = historicVehicle;
    this.equivalentInertia = equivalentInertia;
    this.circulationDate = circulationDate;
    this.tractionType = tractionType;
    this.numberOfAxes = numberOfAxes;
    this.vin = vin;
    this.turbo = turbo;
    this.presenceOfCatalyticConverter = presenceOfCatalyticConverter;
  }

  public UUID getId() {
    return id;
  }

  public String getCategory() {
    return category;
  }

  public String getHistoricVehicle() {
    return historicVehicle;
  }

  public Integer getEquivalentInertia() {
    return equivalentInertia;
  }

  public LocalDate getCirculationDate() {
    return circulationDate;
  }

  public String getTractionType() {
    return tractionType;
  }

  public Integer getNumberOfAxes() {
    return numberOfAxes;
  }

  public String getVin() {
    return vin;
  }

  public String getTurbo() {
    return turbo;
  }

  public String getPresenceOfCatalyticConverter() {
    return presenceOfCatalyticConverter;
  }

  public void updateId(UUID id) {
    this.id = id;
  }

  public void updateCategory(String category) {
    this.category = category;
  }

  public void updateHistoricVehicle(String historicVehicle) {
    this.historicVehicle = historicVehicle;
  }

  public void updateEquivalentInertia(Integer equivalentInertia) {
    this.equivalentInertia = equivalentInertia;
  }

  public void updateCirculationDate(LocalDate circulationDate) {
    this.circulationDate = circulationDate;
  }

  public void updateTractionType(String tractionType) {
    this.tractionType = tractionType;
  }

  public void updateNumberOfAxes(Integer numberOfAxes) {
    this.numberOfAxes = numberOfAxes;
  }

  public void updateVin(String vin) {
    this.vin = vin;
  }

  public void updateTurbo(String turbo) {
    this.turbo = turbo;
  }

  public void updatePresenceOfCatalyticConverter(String presenceOfCatalyticConverter) {
    this.presenceOfCatalyticConverter = presenceOfCatalyticConverter;
  }

}
