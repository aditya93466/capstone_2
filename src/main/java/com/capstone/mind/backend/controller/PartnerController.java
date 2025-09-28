package com.capstone.mind.backend.controller;

import com.capstone.mind.backend.dto.*;
import com.capstone.mind.backend.service.PartnerService;
import com.capstone.mind.backend.util.PaginationUtils;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/partners")
@RequiredArgsConstructor
public class PartnerController {

    private final PartnerService partnerService;

    @PostMapping
    public ResponseEntity<PartnerResponse> createPartner(@Valid @RequestBody PartnerRequest request) {
        PartnerResponse response = partnerService.createPartner(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PartnerResponse> getPartner(@PathVariable Long id) {
        PartnerResponse response = partnerService.getPartner(id);
        return ResponseEntity.ok(response);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PartnerResponse> updatePartner(@PathVariable Long id,
                                                         @Valid @RequestBody PartnerRequest request) {
        PartnerResponse response = partnerService.updatePartner(id, request);
        return ResponseEntity.ok(response);
    }

    @GetMapping
    public ResponseEntity<PaginationResponse<PartnerResponse>> listPartners(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email,
            @PageableDefault(size = 20) Pageable pageable) {

        PartnerFilterRequest filter = PartnerFilterRequest.builder()
                .name(name)
                .email(email)
                .build();

        Page<PartnerResponse> page = partnerService.listPartners(filter, pageable);
        PaginationResponse<PartnerResponse> response = PaginationUtils.buildResponse(page);

        return ResponseEntity.ok(response);
    }
}
