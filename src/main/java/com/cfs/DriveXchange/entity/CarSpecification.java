package com.cfs.DriveXchange.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Fetch;

@Entity
@Table(name = "Carspecification")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CarSpecification {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "Car_id", nullable = false,unique = true)
    private Car car;
    private Integer engineCc;
    private String torque;
    private String power;
    private Double mileage;
    private Integer seatingCapacity;
    private String bodyType;

    public void setEngineCc(String engineCc) {
    }
}
