package com.cfs.DriveXchange.Dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InspectionReportDto {

    private Long carId;
    private Long inspectionBy;
    private Double engineScore;
    private Double exteriorScore;
    private Double interiorScore;
    private Double overallScore;
    private Double tyreScore;
    private String reportNotes;
}
