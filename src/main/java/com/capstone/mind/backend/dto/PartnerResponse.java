package com.capstone.mind.backend.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PartnerResponse {
    private Long id;
    private String partnerName;
    private String type;
    private String email;
    private String mobile;
    private String contactNumber;
    private String pan;
    private String gst;
    private LocalDateTime dateOfAgreement;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
