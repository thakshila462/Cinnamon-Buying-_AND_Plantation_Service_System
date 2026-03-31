package lk.ijse.system_backend.controller;

import lk.ijse.system_backend.dto.CinnamonBuyingRequestDTO;
import lk.ijse.system_backend.entity.CinnamonBuingReuqest;
import lk.ijse.system_backend.entity.CinnamonPrice;
import lk.ijse.system_backend.Repository.CinnamonBuyingRequestRepository;
import lk.ijse.system_backend.Repository.CinnamonPriceRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/v1/cinnamon")
@CrossOrigin(origins = "*")
public class CinnamonRequestController {

    private final CinnamonBuyingRequestRepository requestRepository;
    private final CinnamonPriceRepository priceRepository;

    public CinnamonRequestController(CinnamonBuyingRequestRepository requestRepository, CinnamonPriceRepository priceRepository) {
        this.requestRepository = requestRepository;
        this.priceRepository = priceRepository;
    }

    // ------------------------
    // CREATE request
    // ------------------------
    @PostMapping("/request")
    public ResponseEntity<CinnamonBuingReuqest> createRequest(@RequestBody CinnamonBuyingRequestDTO dto) {
        CinnamonPrice cinnamon = priceRepository.findById(dto.getCinnamonId())
                .orElseThrow(() -> new RuntimeException("Cinnamon not found"));

        CinnamonBuingReuqest request = new CinnamonBuingReuqest(
                dto.getUserId(),
                cinnamon,
                dto.getQuantity(),
                dto.getPricePerUnit(),
                dto.getNote(),
                "PENDING",
                LocalDateTime.now()
        );

        requestRepository.save(request);
        return ResponseEntity.ok(request);
    }

    // ------------------------
    // GET all requests
    // ------------------------
    @GetMapping("/all")
    public ResponseEntity<List<CinnamonBuingReuqest>> getAllRequests() {
        return ResponseEntity.ok(requestRepository.findAll());
    }

    // ------------------------
    // GET requests by user
    // ------------------------
    @GetMapping("/by-user/{userId}")
    public ResponseEntity<List<CinnamonBuingReuqest>> getByUser(@PathVariable Long userId) {
        return ResponseEntity.ok(requestRepository.findByUserId(userId));
    }

    // ------------------------
    // UPDATE status
    // ------------------------
    @PutMapping("/update-status/{id}")
    public ResponseEntity<CinnamonBuingReuqest> updateStatus(@PathVariable Long id, @RequestParam String status) {
        CinnamonBuingReuqest request = requestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Request not found"));
        request.setStatus(status);
        requestRepository.save(request);
        return ResponseEntity.ok(request);
    }

    // ------------------------
    // DELETE request
    // ------------------------
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deleteRequest(@PathVariable Long id) {
        requestRepository.deleteById(id);
        return ResponseEntity.ok("Deleted successfully");
    }
}