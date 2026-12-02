package com.alpha.jobportal.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.alpha.jobportal.entity.Company;
@Repository
public interface CompanyRepo extends JpaRepository<Company, Integer> {

}
