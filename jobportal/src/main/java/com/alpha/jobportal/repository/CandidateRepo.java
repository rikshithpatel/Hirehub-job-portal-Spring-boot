package com.alpha.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.jobportal.entity.Candidate;
@Repository
public interface CandidateRepo extends JpaRepository<Candidate, Integer> {

}
