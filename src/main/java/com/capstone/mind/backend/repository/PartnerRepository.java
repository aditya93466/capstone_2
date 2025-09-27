package com.capstone.mind.backend.repository;

import com.capstone.mind.backend.entity.Partner;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PartnerRepository extends JpaRepository<Partner, Long> {
    boolean existsByEmail(String email);

    Page<Partner> findByPartnerNameContainingIgnoreCase(String name, Pageable pageable);
    Page<Partner> findByEmailContainingIgnoreCase(String email, Pageable pageable);
    Page<Partner> findByPartnerNameContainingIgnoreCaseAndEmailContainingIgnoreCase(String name, String email, Pageable pageable);
}
