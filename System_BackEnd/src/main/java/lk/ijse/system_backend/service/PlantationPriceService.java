package lk.ijse.system_backend.service;

import lk.ijse.system_backend.Repository.CinnamonPriceRepository;
import lk.ijse.system_backend.Repository.PlantationPriceRepository;
import lk.ijse.system_backend.dto.CinnamonPriceDto;
import lk.ijse.system_backend.dto.PlantationDto;
import lk.ijse.system_backend.entity.CinnamonPrice;
import lk.ijse.system_backend.entity.Plantationprice;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PlantationPriceService {
    private final PlantationPriceRepository plantationPriceRepository;

    // CREATE
    public Plantationprice savePrice(PlantationDto dto) {
        Plantationprice price = Plantationprice.builder()
                .plantationSize(dto.getPlantationSize())
                .priceForOnePlantPacket(dto.getPriceForOnePlantPacket())
                .countPacketForOnePurchuse((dto.getCountPacketForOnePurchuse()))
                .build();
        return plantationPriceRepository.save(price);
    }



    // READ ALL
    public List<Plantationprice> getAllPrices() {
        return plantationPriceRepository.findAll();
    }

    // READ BY ID
    public Plantationprice getPriceById(Long id) {
        return plantationPriceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plantation price not found with id: " + id));
    }

    // UPDATE
    public Plantationprice updatePrice(Long id, PlantationDto dto) {
        Plantationprice price = plantationPriceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plantation price not found with id: " + id));
        price.setPlantationSize(dto.getPlantationSize());
        price.setPriceForOnePlantPacket(dto.getPriceForOnePlantPacket());
        price.setCountPacketForOnePurchuse((dto.getCountPacketForOnePurchuse()));

        return plantationPriceRepository.save(price);
    }

    // DELETE
    public void deletePrice(Long id) {
        Plantationprice price = plantationPriceRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Plantation price not found with id: " + id));
        plantationPriceRepository.delete(price);
    }
}
