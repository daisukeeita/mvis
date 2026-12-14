package com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleRecord.entity;

import java.time.LocalDate;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.MapsId;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(schema = "fleet", name = "vehicle_other_details")
public class VehicleRecordOtherDetailsJpaEntity {

  @Id
  private UUID id;

  @OneToOne(fetch = FetchType.LAZY, optional = false)
  @MapsId
  @JoinColumn(name = "id")
  private VehicleRecordJpaEntity vehicle;

  @Column(name = "category", length = 50, nullable = false)
  private String category;

  @Column(name = "historic_vehicle")
  private String historicVehicle;

  @Column(name = "equivalent_inertia")
  private Integer equivalentInertia;

  @Column(name = "circulation_date", nullable = false)
  private LocalDate circulationDate;

  @Column(name = "traction_type")
  private String tractionType;

  @Column(name = "number_of_axes")
  private Integer numberOfAxes;

  @Column(name = "vin")
  private String vin;

  @Column(name = "turbo")
  private String turbo;

  @Column(name = "presence_of_catalytic_converter")
  private String presenceOfCatalyticConverter;

  protected VehicleRecordOtherDetailsJpaEntity() {
  }

  public VehicleRecordOtherDetailsJpaEntity(
      VehicleRecordJpaEntity vehicle, String category, String historicVehicle,
      Integer equivalentInertia, LocalDate circulationDate, String tractionType,
      Integer numberOfAxes, String vin, String turbo,
      String presenceOfCatalyticConverter) {
    this.vehicle = vehicle;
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

  public VehicleRecordJpaEntity getVehicle() {
    return vehicle;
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

  public void updateVehicle(VehicleRecordJpaEntity vehicle) {
    this.vehicle = vehicle;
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
