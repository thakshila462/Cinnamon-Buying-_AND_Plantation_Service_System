package lk.ijse.system_backend.Repository;

import lk.ijse.system_backend.entity.ServiceRequest;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ServiceRequestRepository extends JpaRepository<ServiceRequest, Long> {

    Optional<ServiceRequest> findTopByUser_IdOrderByIdDesc(Long userId);

    Optional<ServiceRequest> findByServiceId(String serviceId);

    List<ServiceRequest> findAllByOrderByIdDesc();
}