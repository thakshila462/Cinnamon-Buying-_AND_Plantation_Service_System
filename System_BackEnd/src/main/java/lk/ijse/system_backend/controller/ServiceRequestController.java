package lk.ijse.system_backend.controller;

import lk.ijse.system_backend.dto.ServiceRequestAdminDetailDto;
import lk.ijse.system_backend.dto.ServiceRequestAdminListDto;
import lk.ijse.system_backend.dto.ServiceRequestDto;
import lk.ijse.system_backend.dto.ServiceRequestPaymentSyncDto;
import lk.ijse.system_backend.dto.ServiceRequestSummaryDto;

import lk.ijse.system_backend.service.ServicerequestService;
import lk.ijse.system_backend.util.APIResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/service-request")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class ServiceRequestController {

    private final ServicerequestService service;

    @PostMapping
    public ResponseEntity<APIResponse<String>> save(@RequestBody ServiceRequestDto dto){

        service.save(dto);

        return ResponseEntity.ok(
                new APIResponse<>(200,"Saved",null)
        );
    }

    @GetMapping("/by-service-id")
    public ResponseEntity<APIResponse<ServiceRequestSummaryDto>> getByServiceId(
            @RequestParam("serviceId") String serviceId) {
        ServiceRequestSummaryDto summary = service.getByServiceId(serviceId);
        return ResponseEntity.ok(new APIResponse<>(200, "OK", summary));
    }

    @PutMapping("/payment-sync")
    public ResponseEntity<APIResponse<String>> syncPayment(@RequestBody ServiceRequestPaymentSyncDto dto) {
        service.syncPayment(dto);
        return ResponseEntity.ok(new APIResponse<>(200, "Payment recorded", null));
    }

    @GetMapping("/admin/list")
    public ResponseEntity<APIResponse<List<ServiceRequestAdminListDto>>> listForAdmin() {
        return ResponseEntity.ok(new APIResponse<>(200, "OK", service.listForAdmin()));
    }

    @GetMapping("/admin/{id}")
    public ResponseEntity<APIResponse<ServiceRequestAdminDetailDto>> adminDetail(@PathVariable Long id) {
        return ResponseEntity.ok(new APIResponse<>(200, "OK", service.getAdminDetail(id)));
    }

    @PatchMapping("/admin/{id}/complete")
    public ResponseEntity<APIResponse<ServiceRequestAdminDetailDto>> markCompleted(@PathVariable Long id) {
        return ResponseEntity.ok(new APIResponse<>(200, "Updated", service.markCompleted(id)));
    }
}