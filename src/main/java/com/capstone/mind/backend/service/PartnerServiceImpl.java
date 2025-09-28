package com.capstone.mind.backend.service;

import com.capstone.mind.backend.dto.*;
import com.capstone.mind.backend.entity.Partner;
import com.capstone.mind.backend.exception.DuplicateEmailException;
import com.capstone.mind.backend.exception.PartnerNotFoundException;
import com.capstone.mind.backend.repository.PartnerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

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

        Partner partner = Partner.builder()
                .partnerName(request.getPartnerName())
                .type(request.getType())
                .email(request.getEmail())
                .mobile(request.getMobile())
                .contactNumber(request.getContactNumber())
                .pan(request.getPan())
                .gst(request.getGst())
                .dateOfAgreement(request.getDateOfAgreement())
                .build();

        Partner saved = partnerRepository.save(partner);
        return toResponse(saved);
    }

    @Override
    @Transactional(readOnly = true)
    public PartnerResponse getPartner(Long id) {
        Partner partner = partnerRepository.findById(id)
                .orElseThrow(() -> new PartnerNotFoundException("Partner not found with id " + id));
        return toResponse(partner);
    }

    @Override
    @Transactional
    public PartnerResponse updatePartner(Long id, PartnerRequest request) {
        Partner partner = partnerRepository.findById(id)
                .orElseThrow(() -> new PartnerNotFoundException("Partner not found with id " + id));

        // Check for duplicate email if email is being changed
        if (!partner.getEmail().equals(request.getEmail()) &&
                partnerRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateEmailException("Partner with email " + request.getEmail() + " already exists");
        }

        // Update all fields
        partner.setPartnerName(request.getPartnerName());
        partner.setType(request.getType());
        partner.setEmail(request.getEmail());
        partner.setMobile(request.getMobile());
        partner.setContactNumber(request.getContactNumber());
        partner.setPan(request.getPan());
        partner.setGst(request.getGst());
        partner.setDateOfAgreement(request.getDateOfAgreement());

        Partner updated = partnerRepository.save(partner);
        return toResponse(updated);
    }

    @Override
    @Transactional(readOnly = true)
    public PartnerResponse findByEmail(String email) {
        Partner partner = partnerRepository.findByEmail(email)
                .orElseThrow(() -> new PartnerNotFoundException("Partner not found with email " + email));
        return toResponse(partner);
    }

    @Override
    @Transactional
    public void deletePartner(Long id) {
        if (!partnerRepository.existsById(id)) {
            throw new PartnerNotFoundException("Partner not found with id " + id);
        }
        partnerRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<PartnerResponse> listPartners(PartnerFilterRequest filter, Pageable pageable) {
        String name = filter != null ? filter.getName() : null;
        String email = filter != null ? filter.getEmail() : null;

        Page<Partner> partners;
        if (name != null && email != null) {
            partners = partnerRepository.findByPartnerNameContainingIgnoreCaseAndEmailContainingIgnoreCase(name, email, pageable);
        } else if (name != null) {
            partners = partnerRepository.findByPartnerNameContainingIgnoreCase(name, pageable);
        } else if (email != null) {
            partners = partnerRepository.findByEmailContainingIgnoreCase(email, pageable);
        } else {
            partners = partnerRepository.findAll(pageable);
        }

        return partners.map(this::toResponse);
    }

    @Override
    @Transactional(readOnly = true)
    public List<PartnerResponse> getAllPartners() {
        return partnerRepository.findAll().stream()
                .map(this::toResponse)
                .toList();
    }

    @Override
    @Transactional(readOnly = true)
    public boolean existsByEmail(String email) {
        return partnerRepository.existsByEmail(email);
    }


    private PartnerResponse toResponse(Partner partner) {
        return PartnerResponse.builder()
                .id(partner.getId())
                .partnerName(partner.getPartnerName())
                .type(partner.getType())
                .email(partner.getEmail())
                .mobile(partner.getMobile())
                .contactNumber(partner.getContactNumber())
                .pan(partner.getPan())
                .gst(partner.getGst())
                .dateOfAgreement(partner.getDateOfAgreement())
                .createdAt(partner.getCreatedAt())
                .updatedAt(partner.getUpdatedAt())
                .build();
    }
}
