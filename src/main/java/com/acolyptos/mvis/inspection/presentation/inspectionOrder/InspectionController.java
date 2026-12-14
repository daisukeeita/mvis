package com.acolyptos.mvis.inspection.presentation.inspectionOrder;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.acolyptos.mvis.inspection.application.service.InspectionService;
import com.acolyptos.mvis.inspection.presentation.inspectionOrder.create.CreateInspectionOrderRequest;
import com.acolyptos.mvis.inspection.presentation.inspectionOrder.response.InspectionOrderResponse;
import com.acolyptos.mvis.shared.ApiResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/v1/inspection")
public class InspectionController {

  private final InspectionService inspectionService;

  public InspectionController(
      InspectionService inspectionService) {
    this.inspectionService = inspectionService;
  }

  @PostMapping("/order")
  public ResponseEntity<ApiResponse<InspectionOrderResponse>> createInspectionOrder(
      @RequestParam("siteCode") String siteCode,
      @RequestParam("prefix") String prefix,
      @Valid @RequestBody CreateInspectionOrderRequest request) {

    InspectionOrderResponse createdOrder = inspectionService.createInspectionOrder(request, siteCode, prefix);

    ApiResponse<InspectionOrderResponse> response = ApiResponse.success(
        createdOrder,
        "Inspection Order created successfully.",
        HttpStatus.CREATED.value());

    return ResponseEntity.status(HttpStatus.CREATED.value()).body(response);
  }
}
