package com.capstone.mind.backend.controller;

import com.capstone.mind.backend.dto.*;
import com.capstone.mind.backend.service.PartnerService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/partners")
@RequiredArgsConstructor
public class PartnerController {

    private final PartnerService partnerService;

    @PostMapping
    public PartnerResponse create(@RequestBody PartnerRequest request) {
        return partnerService.createPartner(request);
    }

    @GetMapping("/{id}")
    public PartnerResponse get(@PathVariable Long id) {
        return partnerService.getPartner(id);
    }

    @PutMapping("/{id}")
    public PartnerResponse update(@PathVariable Long id, @RequestBody PartnerRequest request) {
        return partnerService.updatePartner(id, request);
    }

    @GetMapping
    public Page<PartnerResponse> list(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) String email,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size) {

        PartnerFilterRequest filter = new PartnerFilterRequest();
        filter.setName(name);
        filter.setEmail(email);

        return partnerService.listPartners(filter, PageRequest.of(page, size));
    }
}
