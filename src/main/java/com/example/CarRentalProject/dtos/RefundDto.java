package com.example.CarRentalProject.dtos;

import com.example.CarRentalProject.entities.Refund;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.security.cert.CertPathBuilder;
import java.time.LocalDate;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class RefundDto {

    private Long id;
    private LocalDate date;
    private Double surcharge;
    private String comment;
    private Long reservationId;

    public static Refund toEntity(RefundDto refundDto) {
        return Refund.builder()
                .id(refundDto.getId())
                .date(refundDto.getDate())
                .surcharge(refundDto.getSurcharge())
                .comment(refundDto.getComment())
                .build();


    }
}
