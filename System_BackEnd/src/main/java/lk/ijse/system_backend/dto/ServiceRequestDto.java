package lk.ijse.system_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ServiceRequestDto {

    private String serviceId;
    private Long userId;
    private Long plantationId;
    private int landSize;
    private String serviceType;
    private double totalCost;
    private String note;
    private double userLat;
    private double userLng;
    private double shopLat;
    private double shopLng;
    private String status;
    private String time;
}