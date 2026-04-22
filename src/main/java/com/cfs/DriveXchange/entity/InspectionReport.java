package com.cfs.DriveXchange.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import javax.swing.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "inspection_reports")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class InspectionReport {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "car_id", nullable = false)
    private Car car;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "inspected_by",nullable = false)
    private User inspectedBy;

    private Double engineScore;
    private Double exteriorScore;
    private Double interiorScore;
    private Double tyreScore;
    private Double OverallScore;

    @Column(columnDefinition = "TEXT")
    private String reportNotes;

    private LocalDateTime reportDate;

    @PrePersist
    private void onCreate(){
        this.reportDate = LocalDateTime.now();
    }

}
