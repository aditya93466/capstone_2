package com.capstone.mind.backend.service;

import com.capstone.mind.backend.dto.*;
import com.capstone.mind.backend.entity.Partner;
import com.capstone.mind.backend.exception.DuplicateEmailException;
import com.capstone.mind.backend.exception.PartnerNotFoundException;
import com.capstone.mind.backend.repository.PartnerRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PartnerServiceImpl implements PartnerService {

    private final PartnerRepository partnerRepository;

    @Override
    @Transactional
    public PartnerResponse createPartner(PartnerRequest request) {
        if (partnerRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException("Partner with email " + request.getEmail() + " already exists");
        }

        Partner partner = new Partner();
        partner.setPartnerName(request.getPartnerName());
        partner.setType(request.getType());
        partner.setEmail(request.getEmail());
        partner.setMobile(request.getMobile());
        partner.setContactNumber(request.getContactNumber());
        partner.setPan(request.getPan());
        partner.setGst(request.getGst());
        partner.setDateOfAgreement(request.getDateOfAgreement());

        Partner saved = partnerRepository.save(partner);
        return toResponse(saved);
    }

    @Override
    @Transactional
    public PartnerResponse updatePartner(Long id, PartnerRequest request) {
        Partner partner = partnerRepository.findById(id)
                .orElseThrow(() -> new PartnerNotFoundException("Partner not found with id " + id));

        partner.setMobile(request.getMobile());
        partner.setContactNumber(request.getContactNumber());
        partner.setGst(request.getGst());

        Partner updated = partnerRepository.save(partner);
        return toResponse(updated);
    }

    @Override
    @Transactional
    public PartnerResponse getPartner(Long id) {
        Partner partner = partnerRepository.findById(id)
                .orElseThrow(() -> new PartnerNotFoundException("Partner not found with id " + id));
        return toResponse(partner);
    }

    @Override
    @Transactional
    public Page<PartnerResponse> listPartners(PartnerFilterRequest filter, Pageable pageable) {
        Page<Partner> partners;

        if (filter.getName() != null && filter.getEmail() != null) {
            partners = partnerRepository.findByPartnerNameContainingIgnoreCaseAndEmailContainingIgnoreCase(
                    filter.getName(), filter.getEmail(), pageable);
        } else if (filter.getName() != null) {
            partners = partnerRepository.findByPartnerNameContainingIgnoreCase(filter.getName(), pageable);
        } else if (filter.getEmail() != null) {
            partners = partnerRepository.findByEmailContainingIgnoreCase(filter.getEmail(), pageable);
        } else {
            partners = partnerRepository.findAll(pageable);
        }

        return partners.map(this::toResponse);
    }

    private PartnerResponse toResponse(Partner partner) {
        PartnerResponse response = new PartnerResponse();
        response.setId(partner.getId());
        response.setPartnerName(partner.getPartnerName());
        response.setType(partner.getType());
        response.setEmail(partner.getEmail());
        response.setMobile(partner.getMobile());
        response.setContactNumber(partner.getContactNumber());
        response.setPan(partner.getPan());
        response.setGst(partner.getGst());
        response.setDateOfAgreement(partner.getDateOfAgreement());
        response.setCreatedAt(partner.getCreatedAt());
        response.setUpdatedAt(partner.getUpdatedAt());
        return response;
    }
}
