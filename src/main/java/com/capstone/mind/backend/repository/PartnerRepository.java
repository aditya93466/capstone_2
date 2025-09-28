package com.capstone.mind.backend.repository;

import com.capstone.mind.backend.entity.Partner;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface PartnerRepository extends JpaRepository<Partner, Long> {
    boolean existsByEmail(String email);

    Optional<Partner> findByEmail(String email);

    Page<Partner> findByPartnerNameContainingIgnoreCase(String name, Pageable pageable);

    Page<Partner> findByEmailContainingIgnoreCase(String email, Pageable pageable);

    Page<Partner> findByPartnerNameContainingIgnoreCaseAndEmailContainingIgnoreCase(
            String name, String email, Pageable pageable);

    @Query("SELECT p FROM Partner p WHERE " +
            "(:name IS NULL OR LOWER(p.partnerName) LIKE LOWER(CONCAT('%', :name, '%'))) AND " +
            "(:email IS NULL OR LOWER(p.email) LIKE LOWER(CONCAT('%', :email, '%')))")
    Page<Partner> findByFilters(@Param("name") String name,
                                @Param("email") String email,
                                Pageable pageable);
}
