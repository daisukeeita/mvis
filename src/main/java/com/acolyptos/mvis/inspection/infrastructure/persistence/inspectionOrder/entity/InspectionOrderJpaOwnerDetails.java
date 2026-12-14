package com.acolyptos.mvis.inspection.infrastructure.persistence.inspectionOrder.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public class InspectionOrderJpaOwnerDetails {

  @Column(name = "snapshot_owner_name", nullable = false)
  private String name;

  @Column(name = "snapshot_owner_address", nullable = false)
  private String address;

  protected InspectionOrderJpaOwnerDetails() {
  }

  public InspectionOrderJpaOwnerDetails(
      String name, String address) {
    this.name = name;
    this.address = address;
  }

  public String getName() {
    return name;
  }

  public String getAddress() {
    return address;
  }
}
