package lk.ijse.system_backend.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "plantation_prices")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Plantationprice {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String plantationSize;

    @Column(nullable = false)
    private double priceForOnePlantPacket;

    @Column(nullable = false)
    private int countPacketForOnePurchuse;

    @Column(nullable = false)
    private Long userId; // link to user
}
