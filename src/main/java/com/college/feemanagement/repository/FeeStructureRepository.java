package com.college.feemanagement.repository;

import com.college.feemanagement.model.FeeStructure;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface FeeStructureRepository extends JpaRepository<FeeStructure, Long> {
    List<FeeStructure> findByCourse(String course);
    List<FeeStructure> findByAcademicYear(Integer academicYear);
    List<FeeStructure> findByCourseAndAcademicYear(String course, Integer academicYear);
}
