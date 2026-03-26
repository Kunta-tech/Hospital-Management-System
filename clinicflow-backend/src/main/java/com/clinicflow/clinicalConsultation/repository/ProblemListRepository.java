package com.clinicflow.clinicalConsultation.repository;
import com.clinicflow.clinicalConsultation.entity.problemList.ProblemList;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
@Repository
public interface ProblemListRepository extends JpaRepository<ProblemList, Long> {
    
}