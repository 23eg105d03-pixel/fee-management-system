package com.college.feemanagement.model;

import jakarta.persistence.*;
import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "fee_records")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeeRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "student_id", nullable = false)
    private Student student;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "fee_structure_id")
    private FeeStructure feeStructure;

    private Integer academicYear;
    private String semester;

    private BigDecimal totalAmount = BigDecimal.ZERO;
    private BigDecimal paidAmount = BigDecimal.ZERO;
    private BigDecimal discountAmount = BigDecimal.ZERO;

    @Enumerated(EnumType.STRING)
    private FeeStatus status = FeeStatus.PENDING;

    private LocalDate dueDate;
    private LocalDate createdDate;

    private String remarks;

    @OneToMany(mappedBy = "feeRecord", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private java.util.List<Payment> payments;

    public BigDecimal getBalanceAmount() {
        BigDecimal effective = totalAmount.subtract(discountAmount != null ? discountAmount : BigDecimal.ZERO);
        return effective.subtract(paidAmount != null ? paidAmount : BigDecimal.ZERO);
    }

    public enum FeeStatus {
        PENDING, PARTIAL, PAID, OVERDUE, WAIVED
    }
}
