package lk.ijse.system_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
@AllArgsConstructor
//@Builder
public class CinnamonPriceDto {
    private  String id;
    private String cinnamonType;
    private double pricePerKg;
    private String date; // yyyy-MM-dd format from frontend
}