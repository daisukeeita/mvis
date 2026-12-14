package com.acolyptos.mvis.vehicle.internal.infrastructure.persistence.vehicleOwner.entity;

import java.util.UUID;

import org.hibernate.annotations.UuidGenerator;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(schema = "fleet", name = "vehicle_owners")
public class VehicleOwnerJpaEntity {

  @Id
  @UuidGenerator(style = UuidGenerator.Style.VERSION_7)
  private UUID id;

  @Column(name = "name", nullable = false, length = 150, unique = true)
  private String name;

  @Column(name = "address", nullable = false)
  private String address;

  protected VehicleOwnerJpaEntity() {
  }

  public VehicleOwnerJpaEntity(String name, String address) {
    this.name = name;
    this.address = address;
  }

  public VehicleOwnerJpaEntity(UUID id, String name, String address) {
    this.id = id;
    this.name = name;
    this.address = address;
  }

  public UUID getId() {
    return id;
  }

  public String getName() {
    return name;
  }

  public String getAddress() {
    return address;
  }
}
