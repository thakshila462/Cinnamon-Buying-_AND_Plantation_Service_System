package lk.ijse.system_backend.dto;

import lombok.Data;

@Data
public class CinnamonBuyingRequestDTO {

    private Long userId;
    private Long cinnamonId; // ID of CinnamonPrice entity
    private int quantity;
    private double pricePerUnit;
    private String note;
}