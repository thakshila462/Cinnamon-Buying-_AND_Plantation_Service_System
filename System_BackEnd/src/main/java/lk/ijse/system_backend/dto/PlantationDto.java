package lk.ijse.system_backend.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PlantationDto {

    private Long id;
    private String plantationSize;
    private double priceForOnePlantPacket;
    private int countPacketForOnePurchuse;
}
