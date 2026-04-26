package com.underwriting.stipulation.adapter.rest;

import com.underwriting.stipulation.domain.entity.Stipulation;
import com.underwriting.stipulation.domain.service.StipulationWorkflowService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/v1/stipulations")
@RequiredArgsConstructor
public class StipulationController {

    private final StipulationWorkflowService workflowService;

    @GetMapping("/loan/{loanId}")
    public ResponseEntity<List<Stipulation>> getStipulations(@PathVariable Long loanId) {
        return ResponseEntity.ok(workflowService.getStipulationsByLoan(loanId));
    }

    @PatchMapping("/{stipId}/status")
    public ResponseEntity<Stipulation> updateStatus(
            @PathVariable Long stipId,
            @RequestBody Map<String, String> body,
            @RequestHeader(value = "X-User-Id", defaultValue = "system") String userId) {
        
        String newStatus = body.get("status");
        return ResponseEntity.ok(workflowService.updateStatus(stipId, newStatus, userId));
    }
}
