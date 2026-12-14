package com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder.entity;

import java.time.LocalDate;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class InspectionOrderJpaVehicleDetails {

  @Column(name = "snapshot_plate_number", nullable = false)
  private String plateNumber;

  @Column(name = "snapshot_chassis_number", nullable = false)
  private String chassisNumber;

  @Column(name = "snapshot_engine_number", nullable = false)
  private String engineNumber;

  @Column(name = "snapshot_mv_file_number", nullable = false)
  private String mvFileNumber;

  @Column(name = "snapshot_body_type", nullable = false)
  private String bodyType;

  @Column(name = "snapshot_color", nullable = false)
  private String color;

  @Column(name = "snapshot_manufacturer", nullable = false)
  private String manufacturer;

  @Column(name = "snapshot_brand", nullable = false)
  private String brand;

  @Column(name = "snapshot_model_year", nullable = false)
  private Integer modelYear;

  @Column(name = "snapshot_engine_capacity")
  private Integer engineCapacity;

  @Column(name = "snapshot_mileage", nullable = false)
  private Integer mileage;

  @Column(name = "snapshot_maximum_total_weight", nullable = false)
  private Integer maximumTotalWeight;

  @Column(name = "snapshot_date_first_registration", nullable = false)
  private LocalDate dateFirstRegistration;

  protected InspectionOrderJpaVehicleDetails() {
  }

  public InspectionOrderJpaVehicleDetails(
      String plateNumber, String mvFileNumber, String chassisNumber, String engineNumber,
      String bodyType, String color, String manufacturer, String brand,
      Integer modelYear, Integer engineCapacity, Integer mileage, Integer maximumTotalWeight,
      LocalDate dateFirstRegistration) {

    this.plateNumber = plateNumber;
    this.mvFileNumber = mvFileNumber;
    this.chassisNumber = chassisNumber;
    this.engineNumber = engineNumber;
    this.bodyType = bodyType;
    this.color = color;
    this.manufacturer = manufacturer;
    this.brand = brand;
    this.modelYear = modelYear;
    this.engineCapacity = engineCapacity;
    this.mileage = mileage;
    this.maximumTotalWeight = maximumTotalWeight;
    this.dateFirstRegistration = dateFirstRegistration;
  }

  public String getPlateNumber() {
    return plateNumber;
  }

  public String getChassisNumber() {
    return chassisNumber;
  }

  public String getEngineNumber() {
    return engineNumber;
  }

  public String getMvFileNumber() {
    return mvFileNumber;
  }

  public String getBodyType() {
    return bodyType;
  }

  public String getColor() {
    return color;
  }

  public String getManufacturer() {
    return manufacturer;
  }

  public String getBrand() {
    return brand;
  }

  public Integer getModelYear() {
    return modelYear;
  }

  public Integer getEngineCapacity() {
    return engineCapacity;
  }

  public Integer getMileage() {
    return mileage;
  }

  public Integer getMaximumTotalWeight() {
    return maximumTotalWeight;
  }

  public LocalDate getDateFirstRegistration() {
    return dateFirstRegistration;
  }

}
