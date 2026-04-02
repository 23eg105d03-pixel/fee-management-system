package com.college.feemanagement.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import java.math.BigDecimal;

@Entity
@Table(name = "fee_structures")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class FeeStructure {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Fee name is required")
    private String feeName;

    @NotBlank(message = "Course is required")
    private String course;

    @NotNull(message = "Academic year is required")
    private Integer academicYear;

    @NotNull(message = "Tuition fee is required")
    @DecimalMin(value = "0.0", message = "Fee cannot be negative")
    private BigDecimal tuitionFee;

    private BigDecimal examFee = BigDecimal.ZERO;
    private BigDecimal libraryFee = BigDecimal.ZERO;
    private BigDecimal labFee = BigDecimal.ZERO;
    private BigDecimal sportsFee = BigDecimal.ZERO;
    private BigDecimal hostelFee = BigDecimal.ZERO;
    private BigDecimal transportFee = BigDecimal.ZERO;
    private BigDecimal otherFee = BigDecimal.ZERO;

    private String description;

    public BigDecimal getTotalFee() {
        BigDecimal total = tuitionFee;
        if (examFee != null) total = total.add(examFee);
        if (libraryFee != null) total = total.add(libraryFee);
        if (labFee != null) total = total.add(labFee);
        if (sportsFee != null) total = total.add(sportsFee);
        if (hostelFee != null) total = total.add(hostelFee);
        if (transportFee != null) total = total.add(transportFee);
        if (otherFee != null) total = total.add(otherFee);
        return total;
    }
}
