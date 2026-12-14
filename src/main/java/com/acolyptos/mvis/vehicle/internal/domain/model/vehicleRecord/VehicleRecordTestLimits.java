package com.acolyptos.mvis.vehicle.internal.domain.model.vehicleRecord;

import java.util.UUID;

public class VehicleRecordTestLimits {

  private UUID id;
  private String lightIntensity;
  private String brakeServiceEff;
  private String brakeParkingEff;
  private String brakeServiceDiff;
  private String sideslipDeviation;
  private String suspensionDeviation;
  private String speedDeviation;
  private String soundLevel;
  private String emissionHc;
  private String emissionCo;
  private String opacityK;

  protected VehicleRecordTestLimits() {
  }

  public VehicleRecordTestLimits(
      UUID id,
      String lightIntensity,
      String brakeServiceEff,
      String brakeParkingEff,
      String brakeServiceDiff,
      String sideslipDeviation,
      String suspensionDeviation,
      String speedDeviation,
      String soundLevel,
      String emissionHc,
      String emissionCo,
      String opacityK) {
    this.id = id;
    this.lightIntensity = lightIntensity;
    this.brakeServiceEff = brakeServiceEff;
    this.brakeParkingEff = brakeParkingEff;
    this.brakeServiceDiff = brakeServiceDiff;
    this.sideslipDeviation = sideslipDeviation;
    this.suspensionDeviation = suspensionDeviation;
    this.speedDeviation = speedDeviation;
    this.soundLevel = soundLevel;
    this.emissionCo = emissionCo;
    this.emissionHc = emissionHc;
    this.opacityK = opacityK;
  }

  public UUID getId() {
    return id;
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

  public void updateId(UUID id) {
    this.id = id;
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

  @Override
  public String toString() {
    return "VehicleRecordTestLimits{id=" + id + ", lightIntensity=" + lightIntensity + ", brakeServiceEff="
        + brakeServiceEff + ", brakeParkingEff=" + brakeParkingEff + ", brakeServiceDiff=" + brakeServiceDiff
        + ", sideslipDeviation=" + sideslipDeviation + ", suspensionDeviation=" + suspensionDeviation
        + ", speedDeviation=" + speedDeviation + ", soundLevel=" + soundLevel + ", emissionHc=" + emissionHc
        + ", emissionCo=" + emissionCo + ", opacityK=" + opacityK + "}";
  }

}
