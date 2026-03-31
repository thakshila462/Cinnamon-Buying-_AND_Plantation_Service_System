package lk.ijse.system_backend.controller;

import lk.ijse.system_backend.dto.CinnamonPriceDto;
import lk.ijse.system_backend.dto.PlantationDto;
import lk.ijse.system_backend.entity.CinnamonPrice;
import lk.ijse.system_backend.entity.Plantationprice;
import lk.ijse.system_backend.service.CinnamonPriceService;
import lk.ijse.system_backend.service.PlantationPriceService;
import lk.ijse.system_backend.util.APIResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/plantation_prices")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PlantationPriceController {
    private final PlantationPriceService service;

    // CREATE
    @PostMapping
    public ResponseEntity<APIResponse<String>> savePrice(@RequestBody PlantationDto dto) {
        service.savePrice(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new APIResponse<>(201, "Plantation details saved successfully", null));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<APIResponse<List<Plantationprice>>> getAllPrices() {
        List<Plantationprice> prices = service.getAllPrices();
        return ResponseEntity.ok(
                new APIResponse<>(200, "Plantation details  retrieved successfully", prices));
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<Plantationprice>> getPriceById(@PathVariable Long id) {
        Plantationprice price = service.getPriceById(id);
        return ResponseEntity.ok(
                new APIResponse<>(200, "Plantation details  retrieved successfully", price));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<String>> updatePrice(
            @PathVariable Long id,
            @RequestBody PlantationDto dto) {
        service.updatePrice(id, dto);
        return ResponseEntity.ok(
                new APIResponse<>(200, "Plantation details  updated successfully", null));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<String>> deletePrice(@PathVariable Long id) {
        service.deletePrice(id);
        return ResponseEntity.ok(
                new APIResponse<>(200, "Cinnamon price deleted successfully", null));
    }
}
