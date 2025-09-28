package com.capstone.mind.backend.service;

import com.capstone.mind.backend.dto.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.util.List;

public interface PartnerService {
    PartnerResponse createPartner(PartnerRequest request);

    PartnerResponse getPartner(Long id);

    PartnerResponse updatePartner(Long id, PartnerRequest request);

    void deletePartner(Long id);

    Page<PartnerResponse> listPartners(PartnerFilterRequest filter, Pageable pageable);

    List<PartnerResponse> getAllPartners();

    boolean existsByEmail(String email);

    PartnerResponse findByEmail(String email);
}
