package com.acolyptos.mvis.vehicle.internal.domain.model.vehicleRecord;

import java.time.LocalDate;
import java.util.UUID;

import com.acolyptos.mvis.vehicle.internal.domain.model.vehicleOwner.VehicleOwner;

public class VehicleRecord {

  private UUID id;
  private VehicleOwner owner;
  private String fuelType;
  private String hybridType;
  private Integer modelYear;
  private Integer engineCapacity;
  private String categoryType;
  private String chassisNumber;
  private String engineNumber;
  private String mvFileNumber;
  private String plateNumber;
  private String color;
  private String manufacturer;
  private String brand;
  private Integer mileage;
  private Integer maximumTotalWeight;
  private LocalDate dateFirstRegistration;
  private VehicleRecordTestLimits testLimits;
  private VehicleRecordOtherDetails otherDetails;

  protected VehicleRecord() {
  }

  public VehicleRecord(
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

  public VehicleRecord(
      UUID id, String fuelType, String hybridType, Integer modelYear,
      Integer engineCapacity, String categoryType, String chassisNumber,
      String engineNumber, String mvFileNumber, String plateNumber,
      String color, String manufacturer, String brand, Integer mileage,
      Integer maximumTotalWeight, LocalDate dateFirstRegistration) {
    this.id = id;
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

  public void assignOwner(String name, String address) {
    this.owner = new VehicleOwner(name, address);
  }

  public void assignOwner(UUID id, String name, String address) {
    this.owner = new VehicleOwner(id, name, address);
  }

  public void assignTestLimits(
      String lightIntensity, String brakeServiceEff,
      String brakeParkingEff, String brakeServiceDiff, String sideslipDeviation,
      String suspensionDeviation, String speedDeviation, String soundLevel, String emissionHc,
      String emissionCo, String opacityK) {

    this.testLimits = new VehicleRecordTestLimits(
        this.id, lightIntensity, brakeServiceEff,
        brakeParkingEff, brakeServiceDiff, sideslipDeviation,
        suspensionDeviation, speedDeviation, soundLevel,
        emissionHc, emissionCo, opacityK);
  }

  public void assignOtherDetails(
      String category, String historicVehicle,
      Integer equivalentInertia, LocalDate circulationDate, String tractionType,
      Integer numberOfAxes, String vin, String turbo,
      String presenceOfCatalyticConverter) {

    this.otherDetails = new VehicleRecordOtherDetails(
        this.id, category, historicVehicle, equivalentInertia,
        circulationDate, tractionType, numberOfAxes,
        vin, turbo, presenceOfCatalyticConverter);
  }

  public UUID getId() {
    return id;
  }

  public VehicleOwner getOwner() {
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

  public VehicleRecordTestLimits getTestLimits() {
    return testLimits;
  }

  public VehicleRecordOtherDetails getOtherDetails() {
    return otherDetails;
  }

  public void updateId(UUID id) {
    this.id = id;
  }

  public void updateOwner(VehicleOwner owner) {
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

  @Override
  public String toString() {
    return "VehicleRecord{id=" + id + ", owner=" + owner + ", fuelType=" + fuelType + ", hybridType=" + hybridType
        + ", modelYear=" + modelYear + ", engineCapacity=" + engineCapacity + ", categoryType=" + categoryType
        + ", chassisNumber=" + chassisNumber + ", engineNumber=" + engineNumber + ", mvFileNumber=" + mvFileNumber
        + ", plateNumber=" + plateNumber + ", color=" + color + ", manufacturer=" + manufacturer + ", brand=" + brand
        + ", mileage=" + mileage + ", maximumTotalWeight=" + maximumTotalWeight + ", dateFirstRegistration="
        + dateFirstRegistration + ", testLimits=" + testLimits + ", otherDetails=" + otherDetails + "}";
  }

}
