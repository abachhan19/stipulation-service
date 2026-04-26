package com.underwriting.stipulation.domain.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "STIPULATION")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Stipulation {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "stip_gen")
    @SequenceGenerator(name = "stip_gen", sequenceName = "STIPULATION_SEQ", allocationSize = 1)
    private Long stipulationId;

    private Long loanId;
    private String category; // INCOME, ASSET, CREDIT, PROPERTY
    private String stipType; // PAY_STUB, BANK_STATEMENT, etc.
    @Column(length = 1000)
    private String description;
    
    private String status; // GENERATED, PENDING, SUBMITTED, CLEARED, REJECTED
    private String ownerRole; // BORROWER, PROCESSOR
    private String timingClass; // PRIOR_TO_APPROVAL, PRIOR_TO_CLOSE

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    private String createdBy;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
        this.updatedAt = LocalDateTime.now();
        if (this.status == null) this.status = "GENERATED";
    }

    @PreUpdate
    public void preUpdate() {
        this.updatedAt = LocalDateTime.now();
    }
}
