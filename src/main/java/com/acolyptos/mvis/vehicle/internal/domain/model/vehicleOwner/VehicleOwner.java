package com.acolyptos.mvis.vehicle.internal.domain.model.vehicleOwner;

import java.util.UUID;

public class VehicleOwner {

  private UUID id;
  private String name;
  private String address;

  protected VehicleOwner() {
  }

  public VehicleOwner(String name, String address) {
    this.id = null;
    this.name = name;
    this.address = address;
  }

  public VehicleOwner(UUID id, String name, String address) {
    this.id = id;
    this.name = name;
    this.address = address;
  }

  public UUID getId() {
    return id;
  }

  public void updateId(UUID id) {
    this.id = id;
  }

  public String getName() {
    return name;
  }

  public void updateName(String name) {
    this.name = name;
  }

  public String getAddress() {
    return address;
  }

  public void updateAddress(String address) {
    this.address = address;
  }
}
