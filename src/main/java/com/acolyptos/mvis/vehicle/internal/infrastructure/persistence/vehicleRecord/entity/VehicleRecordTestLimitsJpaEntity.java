package com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleRecord.entity;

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
@Table(schema = "fleet", name = "vehicle_test_limits")
public class VehicleRecordTestLimitsJpaEntity {

  @Id
  private UUID id;

  @OneToOne(fetch = FetchType.LAZY, optional = false)
  @MapsId
  @JoinColumn(name = "id")
  private VehicleRecordJpaEntity vehicle;

  @Column(name = "light_intensity", length = 10, nullable = false)
  private String lightIntensity;

  @Column(name = "brake_service_eff", length = 5, nullable = false)
  private String brakeServiceEff;

  @Column(name = "brake_parking_eff", length = 5, nullable = false)
  private String brakeParkingEff;

  @Column(name = "brake_service_diff", length = 5, nullable = false)
  private String brakeServiceDiff;

  @Column(name = "sideslip_deviation", length = 5, nullable = false)
  private String sideslipDeviation;

  @Column(name = "suspension_deviation", length = 5, nullable = false)
  private String suspensionDeviation;

  @Column(name = "speed_deviation", length = 5, nullable = false)
  private String speedDeviation;

  @Column(name = "sound_level", length = 5, nullable = false)
  private String soundLevel;

  @Column(name = "emission_hc", length = 10)
  private String emissionHc;

  @Column(name = "emission_co", length = 10)
  private String emissionCo;

  @Column(name = "opacity_k", length = 5)
  private String opacityK;

  protected VehicleRecordTestLimitsJpaEntity() {
  }

  public VehicleRecordTestLimitsJpaEntity(
      VehicleRecordJpaEntity vehicle, String lightIntensity, String brakeServiceEff,
      String brakeParkingEff, String brakeServiceDiff, String sideslipDeviation,
      String suspensionDeviation, String speedDeviation, String soundLevel, String emissionHc,
      String emissionCo, String opacityK) {
    this.vehicle = vehicle;
    this.lightIntensity = lightIntensity;
    this.brakeServiceEff = brakeServiceEff;
    this.brakeParkingEff = brakeParkingEff;
    this.brakeServiceDiff = brakeServiceDiff;
    this.sideslipDeviation = sideslipDeviation;
    this.suspensionDeviation = suspensionDeviation;
    this.speedDeviation = speedDeviation;
    this.soundLevel = soundLevel;
    this.emissionHc = emissionHc;
    this.emissionCo = emissionCo;
    this.opacityK = opacityK;
  }

  public UUID getId() {
    return id;
  }

  public VehicleRecordJpaEntity getVehicle() {
    return vehicle;
  }

  public String getLightIntensity() {
    return lightIntensity;
  }

  public String getBrakeServiceEff() {
    return brakeServiceEff;
  }

  public String getBrakeParkingEff() {
    return brakeParkingEff;
  }

  public String getBrakeServiceDiff() {
    return brakeServiceDiff;
  }

  public String getSideslipDeviation() {
    return sideslipDeviation;
  }

  public String getSuspensionDeviation() {
    return suspensionDeviation;
  }

  public String getSpeedDeviation() {
    return speedDeviation;
  }

  public String getSoundLevel() {
    return soundLevel;
  }

  public String getEmissionHc() {
    return emissionHc;
  }

  public String getEmissionCo() {
    return emissionCo;
  }

  public String getOpacityK() {
    return opacityK;
  }

  public void updateVehicle(VehicleRecordJpaEntity vehicle) {
    this.vehicle = vehicle;
  }

  public void updateLightIntensity(String lightIntensity) {
    this.lightIntensity = lightIntensity;
  }

  public void updateBrakeServiceEff(String brakeServiceEff) {
    this.brakeServiceEff = brakeServiceEff;
  }

  public void updateBrakeParkingEff(String brakeParkingEff) {
    this.brakeParkingEff = brakeParkingEff;
  }

  public void updateBrakeServiceDiff(String brakeServiceDiff) {
    this.brakeServiceDiff = brakeServiceDiff;
  }

  public void updateSideslipDeviation(String sideslipDeviation) {
    this.sideslipDeviation = sideslipDeviation;
  }

  public void updateSuspensionDeviation(String suspensionDeviation) {
    this.suspensionDeviation = suspensionDeviation;
  }

  public void updateSpeedDeviation(String speedDeviation) {
    this.speedDeviation = speedDeviation;
  }

  public void updateSoundLevel(String soundLevel) {
    this.soundLevel = soundLevel;
  }

  public void updateEmissionHc(String emissionHc) {
    this.emissionHc = emissionHc;
  }

  public void updateEmissionCo(String emissionCo) {
    this.emissionCo = emissionCo;
  }

  public void updateOpacityK(String opacityK) {
    this.opacityK = opacityK;
  }

}
