package lk.ijse.system_backend.entity;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;
@Entity
@Table(name = "cinnamon_buying_requests")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class CinnamonBuingReuqest {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long userId; // FK from User table

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cinnamon_id") // FK to CinnamonPrice
    private CinnamonPrice cinnamon;

    private int quantity;
    private double pricePerUnit;
    private double totalPrice;
    private String note;
    private String status; // PENDING, APPROVED, REJECTED
    private LocalDateTime requestTime;

    public CinnamonBuingReuqest(Long userId, CinnamonPrice cinnamon, int quantity, double pricePerUnit, String note, String pending, LocalDateTime now) {
        this.userId = userId;
        this.cinnamon = cinnamon;
        this.quantity = quantity;
        this.pricePerUnit = pricePerUnit;
        this.note = note;
        this.requestTime = now;

    }

    @PrePersist
    public void calculateTotal() {
        this.totalPrice = this.quantity * this.pricePerUnit;
    }
}