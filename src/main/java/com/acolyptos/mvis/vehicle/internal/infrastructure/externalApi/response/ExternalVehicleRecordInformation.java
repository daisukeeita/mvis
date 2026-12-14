package com.acolyptos.mvis.vehicle.internal.infrastructure.externalApi.response;

import com.fasterxml.jackson.annotation.JsonProperty;

public record ExternalVehicleRecordInformation(
    @JsonProperty("Historic_Vehicle") String historicVehicle,
    @JsonProperty("Equivalent_Inertia") Integer equivalentInertia,
    @JsonProperty("Fuel_Type") String fuelType,
    @JsonProperty("Traction_Type") String tractionType,
    @JsonProperty("Number_Of_Axes") Integer numberOfAxes,
    @JsonProperty("Model_Year") String modelYear,
    @JsonProperty("Engine_Capacity") Integer engineCapacity,
    @JsonProperty("Category") String category,
    @JsonProperty("Category_Type") String categoryType,
    @JsonProperty("Chassis") String chassis,
    @JsonProperty("Engine") String engine,
    @JsonProperty("MV_File_No") String mvFileNo,
    @JsonProperty("Circulation_Date") String circulationDate,
    @JsonProperty("Color") String color,
    @JsonProperty("License_Plate") String licensePlate,
    @JsonProperty("Manufacturer") String manufacturer,
    @JsonProperty("Brand") String brand,
    @JsonProperty("Mileage") Integer mileage,
    @JsonProperty("VIN") String vin,
    @JsonProperty("Turbo") String turbo,
    @JsonProperty("Presence_Of_Catalytic_Converter") String presenceOfCatalyticConverter,
    @JsonProperty("Maximum_Total_Weight") Integer maximumTotalWeight,
    @JsonProperty("Date_First_Registration") String dateFirstRegistration

) {
}
