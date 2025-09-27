package com.capstone.mind.backend.service;

import com.capstone.mind.backend.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface PartnerService {
    PartnerResponse createPartner(PartnerRequest request);
    PartnerResponse getPartner(Long id);
    PartnerResponse updatePartner(Long id, PartnerRequest request);
    Page<PartnerResponse> listPartners(PartnerFilterRequest filter, Pageable pageable);
}
