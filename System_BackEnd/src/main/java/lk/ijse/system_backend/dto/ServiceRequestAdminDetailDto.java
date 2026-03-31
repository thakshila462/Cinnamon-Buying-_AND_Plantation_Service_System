package lk.ijse.system_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceRequestAdminDetailDto {

    private Long id;
    private String serviceId;
    private Long userId;
    private double totalCost;
    private String status;
    private int landSize;
    private String serviceType;
    private String note;
    private String time;
    private Long plantationId;
    private double userLat;
    private double userLng;
    private String paymentMethod;
    private String bankProofFileName;
    private Long bankProofFileSize;
    private String bankProofMimeType;
    /** Raw base64 without data: prefix; null if not stored */
    private String bankProofBase64;
}
