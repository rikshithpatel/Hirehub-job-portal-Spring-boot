package com.alpha.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.jobportal.entity.Experience;
@Repository
public interface ExperienceRepo extends JpaRepository<Experience, Integer>{

}
