package lk.ijse.system_backend.service;

import lk.ijse.system_backend.Repository.CinnamonPriceRepository;
import lk.ijse.system_backend.dto.CinnamonPriceDto;
import lk.ijse.system_backend.entity.CinnamonPrice;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class CinnamonPriceService {

    private final CinnamonPriceRepository repository;

    // CREATE
    public CinnamonPrice savePrice(CinnamonPriceDto dto) {
        CinnamonPrice price = CinnamonPrice.builder()
                .cinnamonType(dto.getCinnamonType())
                .pricePerKg(dto.getPricePerKg())
                .date(LocalDate.parse(dto.getDate()))
                .build();
        return repository.save(price);
    }

    // READ ALL
    public List<CinnamonPrice> getAllPrices() {
        return repository.findAll();
    }

    // READ BY ID
    public CinnamonPrice getPriceById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cinnamon price not found with id: " + id));
    }

    // UPDATE
    public CinnamonPrice updatePrice(Long id, CinnamonPriceDto dto) {
        CinnamonPrice price = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cinnamon price not found with id: " + id));
        price.setCinnamonType(dto.getCinnamonType());
        price.setPricePerKg(dto.getPricePerKg());
        price.setDate(LocalDate.parse(dto.getDate()));

        return repository.save(price);
    }

    // DELETE
    public void deletePrice(Long id) {
        CinnamonPrice price = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cinnamon price not found with id: " + id));
        repository.delete(price);
    }
}