package com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleRecord.entity;

import java.time.LocalDate;
import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;

import com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleOwner.entity.VehicleOwnerJpaEntity;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.ForeignKey;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(schema = "fleet", name = "vehicles")
public class VehicleRecordJpaEntity {

  @Id
  @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
  private UUID id;

  @ManyToOne(fetch = FetchType.LAZY, optional = false)
  @JoinColumn(name = "owner_id", nullable = false, foreignKey = @ForeignKey(name = "vehicles_owner_id_fkey"))
  private VehicleOwnerJpaEntity owner;

  @Column(name = "fuel_type", length = 10, nullable = false)
  private String fuelType;

  @Column(name = "hybrid_type", length = 15)
  private String hybridType;

  @Column(name = "model_year", nullable = false)
  private Integer modelYear;

  @Column(name = "engine_capacity")
  private Integer engineCapacity;

  @Column(name = "category_type", length = 30, nullable = false)
  private String categoryType;

  @Column(name = "chassis_number", length = 20, unique = true, nullable = false)
  private String chassisNumber;

  @Column(name = "engine_number", length = 20, unique = true, nullable = false)
  private String engineNumber;

  @Column(name = "mv_file_number", length = 20, unique = true, nullable = false)
  private String mvFileNumber;

  @Column(name = "plate_number", length = 20, unique = true, nullable = false)
  private String plateNumber;

  @Column(name = "color", length = 30, nullable = false)
  private String color;

  @Column(name = "manufacturer", length = 20, nullable = false)
  private String manufacturer;

  @Column(name = "brand", length = 50, nullable = false)
  private String brand;

  @Column(name = "mileage", nullable = false)
  private Integer mileage;

  @Column(name = "maximum_total_weight", nullable = false)
  private Integer maximumTotalWeight;

  @Column(name = "date_first_registration", nullable = false)
  private LocalDate dateFirstRegistration;

  @OneToOne(mappedBy = "vehicle", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  private VehicleRecordTestLimitsJpaEntity testLimits;

  @OneToOne(mappedBy = "vehicle", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
  private VehicleRecordOtherDetailsJpaEntity otherDetails;

  protected VehicleRecordJpaEntity() {
  }

  public VehicleRecordJpaEntity(
      String fuelType, String hybridType, Integer modelYear,
      Integer engineCapacity, String categoryType, String chassisNumber,
      String engineNumber, String mvFileNumber, String plateNumber,
      String color, String manufacturer, String brand, Integer mileage,
      Integer maximumTotalWeight, LocalDate dateFirstRegistration) {
    this.fuelType = fuelType;
    this.hybridType = hybridType;
    this.modelYear = modelYear;
    this.engineCapacity = engineCapacity;
    this.categoryType = categoryType;
    this.chassisNumber = chassisNumber;
    this.engineNumber = engineNumber;
    this.mvFileNumber = mvFileNumber;
    this.plateNumber = plateNumber;
    this.color = color;
    this.manufacturer = manufacturer;
    this.brand = brand;
    this.mileage = mileage;
    this.maximumTotalWeight = maximumTotalWeight;
    this.dateFirstRegistration = dateFirstRegistration;
  }

  public void assignOwner(UUID id, String name, String address) {
    this.owner = new VehicleOwnerJpaEntity(id, name, address);
  }

  public void assignTestLimits(
      String lightIntensity, String brakeServiceEff,
      String brakeParkingEff, String brakeServiceDiff, String sideslipDeviation,
      String suspensionDeviation, String speedDeviation, String soundLevel, String emissionHc,
      String emissionCo, String opacityK) {

    this.testLimits = new VehicleRecordTestLimitsJpaEntity(
        this, lightIntensity, brakeServiceEff, brakeParkingEff,
        brakeServiceDiff, sideslipDeviation, suspensionDeviation,
        speedDeviation, soundLevel, emissionHc, emissionCo,
        opacityK);
  }

  public void assignOtherDetails(
      String category, String historicVehicle,
      Integer equivalentInertia, LocalDate circulationDate, String tractionType,
      Integer numberOfAxes, String vin, String turbo,
      String presenceOfCatalyticConverter) {

    this.otherDetails = new VehicleRecordOtherDetailsJpaEntity(
        this, category, historicVehicle, equivalentInertia,
        circulationDate, tractionType, numberOfAxes,
        vin, turbo, presenceOfCatalyticConverter);
  }

  public UUID getId() {
    return id;
  }

  public VehicleOwnerJpaEntity getOwner() {
    return owner;
  }

  public String getFuelType() {
    return fuelType;
  }

  public String getHybridType() {
    return hybridType;
  }

  public Integer getModelYear() {
    return modelYear;
  }

  public Integer getEngineCapacity() {
    return engineCapacity;
  }

  public String getCategoryType() {
    return categoryType;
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

  public String getPlateNumber() {
    return plateNumber;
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

  public Integer getMileage() {
    return mileage;
  }

  public Integer getMaximumTotalWeight() {
    return maximumTotalWeight;
  }

  public LocalDate getDateFirstRegistration() {
    return dateFirstRegistration;
  }

  public VehicleRecordTestLimitsJpaEntity getTestLimits() {
    return testLimits;
  }

  public VehicleRecordOtherDetailsJpaEntity getOtherDetails() {
    return otherDetails;
  }

  public void updateOwner(VehicleOwnerJpaEntity owner) {
    this.owner = owner;
  }

  public void updateFuelType(String fuelType) {
    this.fuelType = fuelType;
  }

  public void updateHybridType(String hybridType) {
    this.hybridType = hybridType;
  }

  public void updateModelYear(Integer modelYear) {
    this.modelYear = modelYear;
  }

  public void updateEngineCapacity(Integer engineCapacity) {
    this.engineCapacity = engineCapacity;
  }

  public void updateCategoryType(String categoryType) {
    this.categoryType = categoryType;
  }

  public void updateChassisNumber(String chassisNumber) {
    this.chassisNumber = chassisNumber;
  }

  public void updateEngineNumber(String engineNumber) {
    this.engineNumber = engineNumber;
  }

  public void updateMvFileNumber(String mvFileNumber) {
    this.mvFileNumber = mvFileNumber;
  }

  public void updatePlateNumber(String plateNumber) {
    this.plateNumber = plateNumber;
  }

  public void updateColor(String color) {
    this.color = color;
  }

  public void updateManufacturer(String manufacturer) {
    this.manufacturer = manufacturer;
  }

  public void updateBrand(String brand) {
    this.brand = brand;
  }

  public void updateMileage(Integer mileage) {
    this.mileage = mileage;
  }

  public void updateMaximumTotalWeight(Integer maximumTotalWeight) {
    this.maximumTotalWeight = maximumTotalWeight;
  }

  public void updateDateFirstRegistration(LocalDate dateFirstRegistration) {
    this.dateFirstRegistration = dateFirstRegistration;
  }

  public void updateTestLimits(VehicleRecordTestLimitsJpaEntity testLimits) {
    this.testLimits = testLimits;
  }

  public void updateOtherDetails(VehicleRecordOtherDetailsJpaEntity otherDetails) {
    this.otherDetails = otherDetails;
  }

}
