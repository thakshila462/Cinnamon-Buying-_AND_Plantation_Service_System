package lk.ijse.system_backend.service;

import lk.ijse.system_backend.Repository.ServiceRequestRepository;
import lk.ijse.system_backend.Repository.UserRepository;
import lk.ijse.system_backend.dto.ServiceRequestAdminDetailDto;
import lk.ijse.system_backend.dto.ServiceRequestAdminListDto;
import lk.ijse.system_backend.dto.ServiceRequestDto;
import lk.ijse.system_backend.dto.ServiceRequestPaymentSyncDto;
import lk.ijse.system_backend.dto.ServiceRequestSummaryDto;
import lk.ijse.system_backend.entity.ServiceRequest;
import lk.ijse.system_backend.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ServicerequestService {

    private final ServiceRequestRepository repository;
    private final UserRepository userRepository;

    // SAVE NEW REQUEST
    public ServiceRequest save(ServiceRequestDto dto) {
        if (dto == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Request data cannot be null");
        }
        if (dto.getUserId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "User id is required");
        }

        ServiceRequest request = mapDtoToEntity(dto);

        try {
            return repository.save(request);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Failed to save service request", e);
        }
    }

    // GET REQUEST BY ID
    public ServiceRequest getById(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND,
                                "Service request not found with id: " + id));
    }

    public ServiceRequestSummaryDto getByServiceId(String serviceId) {
        if (serviceId == null || serviceId.isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Service id is required");
        }
        ServiceRequest e = repository.findByServiceId(serviceId.trim())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Service request not found for id: " + serviceId));
        return ServiceRequestSummaryDto.builder()
                .id(e.getId())
                .serviceId(e.getServiceId())
                .totalCost(e.getTotalCost())
                .status(e.getStatus())
                .landSize(e.getLandSize())
                .serviceType(e.getServiceType())
                .note(e.getNote())
                .time(e.getTime())
                .plantationId(e.getPlantationId())
                .paymentMethod(e.getPaymentMethod())
                .bankProofFileName(e.getBankProofFileName())
                .build();
    }

    @Transactional
    public void syncPayment(ServiceRequestPaymentSyncDto dto) {
        if (dto == null || dto.getServiceId() == null || dto.getServiceId().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "serviceId is required");
        }
        if (dto.getPaymentMethod() == null || dto.getPaymentMethod().isBlank()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "paymentMethod is required");
        }
        ServiceRequest e = repository.findByServiceId(dto.getServiceId().trim())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Service request not found: " + dto.getServiceId()));

        e.setPaymentMethod(dto.getPaymentMethod().trim());
        e.setBankProofFileName(dto.getBankProofFileName());
        e.setBankProofFileSize(dto.getBankProofFileSize());
        e.setBankProofMimeType(dto.getBankProofMimeType());
        e.setBankProofBase64(normalizeBase64(dto.getBankProofBase64()));
        e.setStatus("PAID");
        repository.save(e);
    }

    private static String normalizeBase64(String raw) {
        if (raw == null || raw.isBlank()) {
            return null;
        }
        int idx = raw.indexOf("base64,");
        if (idx >= 0) {
            return raw.substring(idx + 7).trim();
        }
        return raw.trim();
    }

    @Transactional(readOnly = true)
    public List<ServiceRequestAdminListDto> listForAdmin() {
        return repository.findAllByOrderByIdDesc().stream()
                .map(this::toAdminList)
                .toList();
    }

    private ServiceRequestAdminListDto toAdminList(ServiceRequest e) {
        boolean hasProof = e.getBankProofBase64() != null && !e.getBankProofBase64().isBlank();
        return ServiceRequestAdminListDto.builder()
                .id(e.getId())
                .serviceId(e.getServiceId())
                .userId(e.getUser() != null ? e.getUser().getId() : null)
                .totalCost(e.getTotalCost())
                .status(e.getStatus())
                .landSize(e.getLandSize())
                .serviceType(e.getServiceType())
                .note(e.getNote())
                .time(e.getTime())
                .plantationId(e.getPlantationId())
                .paymentMethod(e.getPaymentMethod())
                .bankProofFileName(e.getBankProofFileName())
                .bankProofFileSize(e.getBankProofFileSize())
                .bankProofMimeType(e.getBankProofMimeType())
                .hasBankProof(hasProof)
                .build();
    }

    @Transactional(readOnly = true)
    public ServiceRequestAdminDetailDto getAdminDetail(Long id) {
        ServiceRequest e = getById(id);
        return ServiceRequestAdminDetailDto.builder()
                .id(e.getId())
                .serviceId(e.getServiceId())
                .userId(e.getUser() != null ? e.getUser().getId() : null)
                .totalCost(e.getTotalCost())
                .status(e.getStatus())
                .landSize(e.getLandSize())
                .serviceType(e.getServiceType())
                .note(e.getNote())
                .time(e.getTime())
                .plantationId(e.getPlantationId())
                .userLat(e.getUserLat())
                .userLng(e.getUserLng())
                .paymentMethod(e.getPaymentMethod())
                .bankProofFileName(e.getBankProofFileName())
                .bankProofFileSize(e.getBankProofFileSize())
                .bankProofMimeType(e.getBankProofMimeType())
                .bankProofBase64(e.getBankProofBase64())
                .build();
    }

    @Transactional
    public ServiceRequestAdminDetailDto markCompleted(Long id) {
        ServiceRequest e = getById(id);
        e.setStatus("COMPLETED");
        repository.save(e);
        return getAdminDetail(id);
    }

    // GET ALL REQUESTS
    public List<ServiceRequest> getAll() {
        return repository.findAll();
    }

    // UPDATE REQUEST
    public ServiceRequest update(Long id, ServiceRequestDto dto) {
        ServiceRequest existing = getById(id);

        existing.setPlantationId(dto.getPlantationId());
        existing.setLandSize(dto.getLandSize());
        existing.setServiceType(dto.getServiceType());
        existing.setTotalCost(dto.getTotalCost());
        existing.setNote(dto.getNote());
        existing.setUserLat(dto.getUserLat());
        existing.setUserLng(dto.getUserLng());
        existing.setShopLat(dto.getShopLat());
        existing.setShopLng(dto.getShopLng());
        existing.setStatus(dto.getStatus() != null ? dto.getStatus() : existing.getStatus());
        existing.setTime(dto.getTime() != null ? dto.getTime() : existing.getTime());

        try {
            return repository.save(existing);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Failed to update service request", e);
        }
    }

    // DELETE REQUEST
    public void delete(Long id) {
        ServiceRequest existing = getById(id);

        try {
            repository.delete(existing);
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR,
                    "Failed to delete service request", e);
        }
    }

    // ✅ HELPER METHOD: DTO → ENTITY
    private ServiceRequest mapDtoToEntity(ServiceRequestDto dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "User not found with id: " + dto.getUserId()));

        return ServiceRequest.builder()
                .serviceId(dto.getServiceId())
                .user(user)
                .plantationId(dto.getPlantationId())
                .landSize(dto.getLandSize())
                .serviceType(dto.getServiceType())
                .totalCost(dto.getTotalCost())
                .note(dto.getNote())
                .userLat(dto.getUserLat())
                .userLng(dto.getUserLng())
                .shopLat(dto.getShopLat())
                .shopLng(dto.getShopLng())
                .status(dto.getStatus() != null ? dto.getStatus() : "PENDING")
                .time(dto.getTime() != null ? dto.getTime() : java.time.Instant.now().toString())
                .build();
    }
}