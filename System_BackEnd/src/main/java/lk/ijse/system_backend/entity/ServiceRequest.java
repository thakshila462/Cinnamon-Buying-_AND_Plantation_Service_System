package lk.ijse.system_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "service_requests")
@Builder
public class ServiceRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String serviceId;

    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "user_id", foreignKey = @ForeignKey(name = "fk_service_request_user"))
    private User user;
    private Long plantationId;         // FK reference to plantation
    private int landSize;              // size of land
    private String serviceType;        // normal / advance
    private double totalCost;          // calculated total cost
    private String note;               // optional note
    private double userLat;            // user's latitude
    private double userLng;            // user's longitude
    private double shopLat;            // shop latitude
    private double shopLng;            // shop longitude
    private String status;             // PENDING / PAID / COMPLETED

    @Column(columnDefinition = "LONGTEXT")
    private String bankProofBase64;    // raw base64 (no data: prefix) or null

    private String bankProofFileName;
    private Long bankProofFileSize;
    private String bankProofMimeType;
    private String paymentMethod;      // card | mobile | bank
    private String time;               // ISO string for request time

    public String getRequestTime() {
        return time;
    }
}