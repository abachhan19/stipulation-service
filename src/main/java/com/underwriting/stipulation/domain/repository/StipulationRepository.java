package com.underwriting.stipulation.domain.repository;

import com.underwriting.stipulation.domain.entity.Stipulation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StipulationRepository extends JpaRepository<Stipulation, Long> {
    List<Stipulation> findByLoanId(Long loanId);
}
