package lk.ijse.system_backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceRequestPaymentSyncDto {

    private String serviceId;
    private String paymentMethod;
    /** Raw base64 or full data URL — server strips prefix */
    private String bankProofBase64;
    private String bankProofFileName;
    private Long bankProofFileSize;
    private String bankProofMimeType;
}
