package com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class InspectionOrderJpaTestLimits {

  @Column(name = "snapshot_light_intensity", nullable = false)
  String lightIntensity;

  @Column(name = "snapshot_brake_service_eff", nullable = false)
  String brakeServiceEff;

  @Column(name = "snapshot_brake_parking_eff", nullable = false)
  String brakeParkingEff;

  @Column(name = "snapshot_brake_service_diff", nullable = false)
  String brakeServiceDiff;

  @Column(name = "snapshot_sideslip_deviation", nullable = false)
  String sideslipDeviation;

  @Column(name = "snapshot_suspension_deviation", nullable = false)
  String suspensionDeviation;

  @Column(name = "snapshot_speed_deviation", nullable = false)
  String speedDeviation;

  @Column(name = "snapshot_sound_level", nullable = false)
  String soundLevel;

  @Column(name = "snapshot_emission_hc")
  String emissionHc;

  @Column(name = "snapshot_emission_co")
  String emissionCo;

  @Column(name = "snapshot_opacity_k")
  String opacityK;

  protected InspectionOrderJpaTestLimits() {
  }

  public InspectionOrderJpaTestLimits(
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
      String opacityK

  ) {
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

  @Override
  public String toString() {
    return "InspectionOrderJpaTestLimits{lightIntensity=" + lightIntensity + ", brakeServiceEff=" + brakeServiceEff
        + ", brakeParkingEff=" + brakeParkingEff + ", brakeServiceDiff=" + brakeServiceDiff + ", sideslipDeviation="
        + sideslipDeviation + ", suspensionDeviation=" + suspensionDeviation + ", speedDeviation=" + speedDeviation
        + ", soundLevel=" + soundLevel + ", emissionHc=" + emissionHc + ", emissionCo=" + emissionCo + ", opacityK="
        + opacityK + "}";
  }

}
