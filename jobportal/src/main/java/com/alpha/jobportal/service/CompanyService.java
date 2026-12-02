package com.alpha.jobportal.service;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import com.alpha.jobportal.dto.CompanyDto;
import com.alpha.jobportal.dto.CreateNewJobDto;
import com.alpha.jobportal.dto.GetjobDetailsDto;
import com.alpha.jobportal.dto.ResponseStructure;
import com.alpha.jobportal.entity.Application;
import com.alpha.jobportal.entity.Company;
import com.alpha.jobportal.entity.Job;
import com.alpha.jobportal.entity.Skill;
import com.alpha.jobportal.exception.CompanyNotFoundException;
import com.alpha.jobportal.exception.JobNotFoundException;
import com.alpha.jobportal.repository.CompanyRepo;
import com.alpha.jobportal.repository.JobRepo;
import com.alpha.jobportal.repository.SkillRepo;
@Service
public class CompanyService {
	@Autowired
	private CompanyRepo companyRepo;
	
	@Autowired
	private SkillRepo skillRepo;

	@Autowired
	private JobRepo jobRepo;
	
	public void registerCompany(CompanyDto companydto) {
		Company company=new Company();
		company.setName(companydto.getName());
		company.setMail(companydto.getMail());
		company.setAddress(companydto.getAddress());
		company.setNoOfEmployee(companydto.getNoOfEmployee());
		company.setPhone(companydto.getPhone());
		company.setCompanyType(companydto.getCompanyType());
		companyRepo.save(company);
		
	}
	
	public void deleteCompany(int id) {
		Company company=companyRepo.findById(id).orElseThrow(()->new CompanyNotFoundException());
		companyRepo.delete(company);
		
	}
	public ResponseStructure<Company> findCompanyById(int id) {
		Company company = companyRepo.findById(id).orElseThrow(() -> new CompanyNotFoundException());
		ResponseStructure<Company> rs = new ResponseStructure<Company>();
		rs.setStatuscode(HttpStatus.FOUND.value());
		rs.setMessage("COMPANY FOUND SUCCESSFULLY");
		rs.setData(company);
		return rs;
	}
	
	
	public void createNewJob(CreateNewJobDto jobDto, int companyId) {
		Company company = companyRepo.findById(companyId).orElseThrow(() -> new CompanyNotFoundException());

		Job job = new Job();
		job.setRole(jobDto.getRole());
		job.setJobDescription(jobDto.getJobDescription());
		job.setNoOfPosition(jobDto.getNoOfPosition());
		job.setSalary(jobDto.getSalary());
		job.setBond(jobDto.getBond());
		job.setCompany(company);
		job.setReqexperience(jobDto.getReqexperience());
		
		List<Skill> skills = jobDto.getRequiredSkills();
		List<Skill> savedSkills = skillRepo.saveAll(skills);
		job.setRequiredSkills(savedSkills);

		LocalDate today = LocalDate.now();

		// Define your custom pattern
		DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

		// Format the date
		String formattedDate = today.format(formatter);

		job.setPostedDate(formattedDate);
		job.setLastDate(jobDto.getLastDate());
		job.setQualification(jobDto.getQualification());
		job.setStatus("active");
		jobRepo.save(job);
		
	}


	


	public void inactiveStatus(int companyId, int jobId) {
		Company company = companyRepo.findById(companyId).orElseThrow(() -> new CompanyNotFoundException());
		Job job = jobRepo.findById(jobId).orElseThrow(() -> new JobNotFoundException());

		if (company.getId() == job.getCompany().getId()) {
			job.setStatus("inactive");
		}
		jobRepo.save(job);
	}

	
	
	public void repost(int companyId, int jobId, String lastDate) {
		Company company = companyRepo.findById(companyId).orElseThrow(() -> new CompanyNotFoundException());
		Job job = jobRepo.findById(jobId).orElseThrow(() -> new JobNotFoundException());

		if (company.getId() == job.getCompany().getId()) {
			Job newjob = new Job();
			newjob.setRole(job.getRole());
			newjob.setRequiredSkills(job.getRequiredSkills());
			newjob.setJobDescription(job.getJobDescription());
			newjob.setNoOfPosition(job.getNoOfPosition());
			newjob.setSalary(job.getSalary());
			newjob.setBond(job.getBond());
			newjob.setReqexperience(job.getReqexperience());

			LocalDate today = LocalDate.now();

			// Define your custom pattern
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");

			// Format the date
			String formattedDate = today.format(formatter);
			newjob.setPostedDate(formattedDate);
			newjob.setCompany(company);
			newjob.setLastDate(lastDate);
			newjob.setQualification(job.getQualification());
			newjob.setStatus("active");
			jobRepo.save(newjob);
		}
	}

	public ResponseStructure<List<GetjobDetailsDto>> getallJobsDetails(int companyid) {
		Company company=companyRepo.findById(companyid).orElseThrow(()->new CompanyNotFoundException());
		
		List<Job> listjobDetail=company.getListJob();
		
		if(listjobDetail.isEmpty()) {
			throw new RuntimeException("No job Applications on this company id");
		}
		
		List<GetjobDetailsDto> jobdetails=new ArrayList<GetjobDetailsDto>();
			for (Job job : listjobDetail) {
				GetjobDetailsDto jobdto=new GetjobDetailsDto();
				jobdto.setRole(job.getRole());
				jobdto.setRequiredSkills(job.getRequiredSkills());
				jobdto.setJobDescription(job.getJobDescription());
				jobdto.setNoOfPosition(job.getNoOfPosition());
				jobdto.setSalary(job.getSalary());
				jobdto.setReqexperience(job.getReqexperience());
				jobdto.setBond(job.getBond());
				jobdto.setStatus(job.getStatus());
				jobdto.setPostedDate(job.getPostedDate());
				jobdto.setLastDate(job.getLastDate());
				jobdto.setQualification(job.getQualification());
				jobdetails.add(jobdto);
				}
			
			ResponseStructure<List<GetjobDetailsDto>> rs=new ResponseStructure<List<GetjobDetailsDto>>();
			rs.setStatuscode(HttpStatus.OK.value());
			rs.setMessage("Applications are found");
			rs.setData(jobdetails);
			return rs;
	}

	public void deleteJobDetailsByCompany(int companyid, int jobid) {
		Company company=companyRepo.findById(companyid).orElseThrow(()->new CompanyNotFoundException());
		Job job=jobRepo.findById(jobid).orElseThrow(()->new JobNotFoundException());
		
//		if(job.getCompany().getId()==companyid)   we can use this condition also
			if(company.getListJob().contains(job)) {
				company.getListJob().remove(job);
					companyRepo.save(company);
					jobRepo.delete(job);
			}else {
				throw new RuntimeException("Job doesnot belongs to this Company");
			}			
	}

	

	public ResponseStructure<Job> updateJobByCompany(int companyid, int jobid, Job job) {
		Company company=companyRepo.findById(companyid).orElseThrow(()->new CompanyNotFoundException());
		Job existingjob=jobRepo.findById(jobid).orElseThrow(()->new JobNotFoundException());
		
		if(existingjob.getCompany().getId()==company.getId()) {
			
			existingjob.setJobDescription(job.getJobDescription());
			existingjob.setReqexperience(job.getReqexperience());
			existingjob.setLastDate(job.getLastDate());
			existingjob.setQualification(job.getQualification());
			existingjob.setBond(job.getBond());
			existingjob.setRole(job.getRole());
			
			jobRepo.save(existingjob);
			companyRepo.save(company);
		}else {
			throw new RuntimeException("Job doesnot belongs to this company");
		}
		ResponseStructure<Job> rs=new ResponseStructure<Job>();
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Job get updated Successfull");
		rs.setData(existingjob);
		return rs;
	}

	public ResponseStructure<Job> companyJobActiveStatus(int companyid, int jobid) {
	Job existingjob=jobRepo.findById(jobid).orElseThrow(()->new JobNotFoundException());
	Company existingcompany=companyRepo.findById(companyid).orElseThrow(()->new CompanyNotFoundException());
	
		if(existingjob.getCompany().getId()==existingcompany.getId()) {
			
			if(existingjob.getStatus()=="Active") {
				existingjob.setStatus("Inactive");
			}
			else if(existingjob.getStatus()=="Inactive"){
				existingjob.setStatus("Active");
			}
		}else {
			throw new RuntimeException("Job doesnot belongs to Company");
		}
		ResponseStructure<Job> rs =new ResponseStructure<Job>();
		rs.setStatuscode(HttpStatus.OK.value());
		rs.setMessage("Job Status Updated");
		rs.setData(existingjob);
		return rs;
	}
	
	
}
