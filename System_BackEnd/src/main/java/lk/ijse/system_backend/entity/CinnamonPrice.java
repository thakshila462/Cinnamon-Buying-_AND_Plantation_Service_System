package lk.ijse.system_backend.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "cinnamon_prices")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CinnamonPrice {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String cinnamonType;

    @Column(nullable = false)
    private double pricePerKg;

    @Column(nullable = false)
    private LocalDate date;



}