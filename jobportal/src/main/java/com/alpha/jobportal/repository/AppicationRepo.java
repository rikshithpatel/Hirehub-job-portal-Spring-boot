package com.alpha.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.jobportal.entity.Application;
@Repository
public interface AppicationRepo extends JpaRepository<Application, Integer>{
    boolean existsByCandidateIdAndJobId(int candidateid, int jobid);


}
