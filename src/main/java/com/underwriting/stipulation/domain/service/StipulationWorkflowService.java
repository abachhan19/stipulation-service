package com.underwriting.stipulation.domain.service;

import com.underwriting.stipulation.domain.entity.Stipulation;
import com.underwriting.stipulation.domain.repository.StipulationRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class StipulationWorkflowService {

    private final StipulationRepository stipulationRepository;

    @Transactional(readOnly = true)
    public List<Stipulation> getStipulationsByLoan(Long loanId) {
        return stipulationRepository.findByLoanId(loanId);
    }

    @Transactional
    public Stipulation updateStatus(Long stipId, String newStatus, String userId) {
        log.info("Updating stipulation {} to status {} by user {}", stipId, newStatus, userId);
        
        Stipulation stip = stipulationRepository.findById(stipId)
                .orElseThrow(() -> new RuntimeException("Stipulation not found: " + stipId));

        // State Machine Validation (Simplified)
        String currentStatus = stip.getStatus();
        if ("CLEARED".equals(currentStatus) && !"GENERATED".equals(newStatus)) {
            throw new IllegalStateException("Cannot update status of a cleared stipulation");
        }

        stip.setStatus(newStatus);
        return stipulationRepository.save(stip);
    }

    @Transactional
    public void autoGenerateFromAus(Long loanId, String ausEngine, List<String> findings) {
        log.info("Auto-generating stipulations for loan {} from {} findings", loanId, ausEngine);
        
        for (String finding : findings) {
            Stipulation stip = Stipulation.builder()
                    .loanId(loanId)
                    .category("AUS_AUTO")
                    .stipType("CONDITION")
                    .description(finding)
                    .status("GENERATED")
                    .ownerRole("BORROWER")
                    .timingClass("PRIOR_TO_APPROVAL")
                    .createdBy("AUS_" + ausEngine)
                    .build();
            stipulationRepository.save(stip);
        }
    }
}
