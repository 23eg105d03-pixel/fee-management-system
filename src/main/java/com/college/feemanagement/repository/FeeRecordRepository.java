package com.college.feemanagement.repository;

import com.college.feemanagement.model.FeeRecord;
import com.college.feemanagement.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import java.math.BigDecimal;
import java.util.List;

@Repository
public interface FeeRecordRepository extends JpaRepository<FeeRecord, Long> {
    List<FeeRecord> findByStudent(Student student);
    List<FeeRecord> findByStudentId(Long studentId);
    List<FeeRecord> findByStatus(FeeRecord.FeeStatus status);
    List<FeeRecord> findByStudentAndAcademicYear(Student student, Integer academicYear);

    @Query("SELECT COALESCE(SUM(f.totalAmount), 0) FROM FeeRecord f")
    BigDecimal getTotalFeeAmount();

    @Query("SELECT COALESCE(SUM(f.paidAmount), 0) FROM FeeRecord f")
    BigDecimal getTotalPaidAmount();

    @Query("SELECT COUNT(f) FROM FeeRecord f WHERE f.status = 'OVERDUE'")
    Long countOverdueFees();

    @Query("SELECT COUNT(f) FROM FeeRecord f WHERE f.status = 'PAID'")
    Long countPaidFees();
}
