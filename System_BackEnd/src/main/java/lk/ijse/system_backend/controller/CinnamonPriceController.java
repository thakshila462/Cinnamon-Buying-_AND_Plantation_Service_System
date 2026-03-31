package lk.ijse.system_backend.controller;

import lk.ijse.system_backend.dto.CinnamonPriceDto;
import lk.ijse.system_backend.entity.CinnamonPrice;
import lk.ijse.system_backend.service.CinnamonPriceService;
import lk.ijse.system_backend.util.APIResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/cinnamon-price")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class CinnamonPriceController {

    private final CinnamonPriceService service;

    // CREATE
    @PostMapping
    public ResponseEntity<APIResponse<String>> savePrice(@RequestBody CinnamonPriceDto dto) {
        service.savePrice(dto);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(new APIResponse<>(201, "Cinnamon price saved successfully", null));
    }

    // READ ALL
    @GetMapping
    public ResponseEntity<APIResponse<List<CinnamonPrice>>> getAllPrices() {
        List<CinnamonPrice> prices = service.getAllPrices();
        return ResponseEntity.ok(
                new APIResponse<>(200, "Cinnamon prices retrieved successfully", prices));
    }

    // READ BY ID
    @GetMapping("/{id}")
    public ResponseEntity<APIResponse<CinnamonPrice>> getPriceById(@PathVariable Long id) {
        CinnamonPrice price = service.getPriceById(id);
        return ResponseEntity.ok(
                new APIResponse<>(200, "Cinnamon price retrieved successfully", price));
    }

    // UPDATE
    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<String>> updatePrice(
            @PathVariable Long id,
            @RequestBody CinnamonPriceDto dto) {
        service.updatePrice(id, dto);
        return ResponseEntity.ok(
                new APIResponse<>(200, "Cinnamon price updated successfully", null));
    }

    // DELETE
    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<String>> deletePrice(@PathVariable Long id) {
        service.deletePrice(id);
        return ResponseEntity.ok(
                new APIResponse<>(200, "Cinnamon price deleted successfully", null));
    }
}