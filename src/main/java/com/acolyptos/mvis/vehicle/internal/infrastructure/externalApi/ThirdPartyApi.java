package com.acolyptos.mvis.vehicle.internal.infrastructure.externalApi;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import com.acolyptos.mvis.vehicle.internal.domain.exception.ExternalApiBadRequestException;
import com.acolyptos.mvis.vehicle.internal.domain.exception.ExternalApiServiceUnavailableException;
import com.acolyptos.mvis.vehicle.internal.domain.exception.VehicleNotFoundException;
import com.acolyptos.mvis.vehicle.internal.infrastructure.externalApi.response.ExternalVehicleRecordResponse;
import com.acolyptos.mvis.vehicle.internal.presentation.lookup.request.VehicleLookupRequest;

@Component
public class ThirdPartyApi {

  private final RestClient restClient;

  @Value("${app.client.api.url.path}")
  private String apiUri;

  public ThirdPartyApi(RestClient restClient) {
    this.restClient = restClient;
  }

  public ExternalVehicleRecordResponse lookupVehicle(VehicleLookupRequest requestBody) {

    return restClient.post()
        .uri(apiUri)
        .contentType(MediaType.APPLICATION_JSON)
        .body(requestBody)
        .retrieve()
        .onStatus(
            HttpStatusCode::is4xxClientError,
            (request, response) -> {
              String errorCode = response.getHeaders().getFirst("error_code");
              String errorCodeMessage = response.getHeaders().getFirst("error_message");

              String modifiedMessage = errorCodeMessage.substring(
                  errorCodeMessage.indexOf(" ") + 1);

              if (errorCode.equals("-20021")) {
                throw new ExternalApiBadRequestException(modifiedMessage);
              }

              if (errorCode.equals("-20005")) {
                throw new ExternalApiBadRequestException(
                    modifiedMessage + ". Please update the details to LTO-LTMS.");
              }

              throw new VehicleNotFoundException("No vehicle record found.");
            })
        .onStatus(
            HttpStatusCode::is5xxServerError,
            (request, response) -> {
              String errorCodeMesage = response.getHeaders().getFirst("Server");

              String modifiedMessage = errorCodeMesage.contains("Maintenance")
                  ? "The LTMS Service is currently under maintenance."
                  : errorCodeMesage;

              throw new ExternalApiServiceUnavailableException(modifiedMessage);
            })
        .body(ExternalVehicleRecordResponse.class);
  }
}
