package lk.ijse.system_backend.Repository;

import lk.ijse.system_backend.entity.CinnamonBuingReuqest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


public interface CinnamonBuyingRequestRepository extends JpaRepository<CinnamonBuingReuqest, Long> {
    List<CinnamonBuingReuqest> findByUserId(Long userId);
}