package com.acolyptos.mvis.inspection.domain.model.inspectionOrder;

public record InspectionOrderTestLimits(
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

  @Override
  public String toString() {
    return "InspectionOrderTestLimits{lightIntensity=" + lightIntensity + ", brakeServiceEff="
        + brakeServiceEff + ", brakeParkingEff=" + brakeParkingEff + ", brakeServiceDiff=" + brakeServiceDiff
        + ", sideslipDeviation=" + sideslipDeviation + ", suspensionDeviation=" + suspensionDeviation
        + ", speedDeviation=" + speedDeviation + ", soundLevel=" + soundLevel + ", emissionHc=" + emissionHc
        + ", emissionCo=" + emissionCo + ", opacityK=" + opacityK + "}";
  }
}
