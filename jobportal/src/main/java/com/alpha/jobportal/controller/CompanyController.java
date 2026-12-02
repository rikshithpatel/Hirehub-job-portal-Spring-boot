package com.alpha.jobportal.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.alpha.jobportal.dto.CompanyDto;
import com.alpha.jobportal.dto.CreateNewJobDto;
import com.alpha.jobportal.dto.ResponseStructure;
import com.alpha.jobportal.entity.Company;
import com.alpha.jobportal.entity.Job;
import com.alpha.jobportal.service.CompanyService;

@RestController
public class CompanyController {
	@Autowired
	private CompanyService companyService;
	
	
@PostMapping("/company/reg")
public void companyregister(@RequestBody CompanyDto companydto) {
	companyService.registerCompany(companydto);
}
@DeleteMapping("/company/delete")
public void companyDelete(@RequestParam int id) {
	companyService.deleteCompany(id);
}
	
@GetMapping("/company/find")
public ResponseStructure<Company> findCompanyById(@RequestParam int id) {

    return companyService.findCompanyById(id);
}


@PostMapping("/company/createnewjob/{companyId}")
public void createNewJob(@RequestBody CreateNewJobDto jobDto,@PathVariable int companyId) {

    companyService.createNewJob(jobDto, companyId);
}

@PatchMapping("/company/job/inactive")
public void inactiveStatus(@RequestParam int companyId,@RequestParam int jobId) {

    companyService.inactiveStatus(companyId, jobId);
}


@PostMapping("/company/job/repost")
public void repost(@RequestParam int companyId,@RequestParam int jobId,@RequestParam String lastDate) {

    companyService.repost(companyId, jobId, lastDate);
}
@GetMapping("/company/getalljobs")
public void getallJobs(@RequestParam int companyid) {
	
	companyService.getallJobsDetails(companyid);
}

@DeleteMapping("/company/{companyid}/job/{jobid}")
public void deleteJobByCompany(@RequestParam int companyid,@RequestParam int jobid) {
	companyService.deleteJobDetailsByCompany(companyid,jobid);
}
@PutMapping("/company/{companyid}/job/{jobid}")
public ResponseStructure<Job> updateJobByCompany(@RequestParam int companyid,@RequestParam int jobid,@RequestParam Job job) {
	return companyService.updateJobByCompany(companyid,jobid,job);
}

@PutMapping("/company/{companyid}/job/{jobid}/activate")
public ResponseStructure<Job> companyJobActive(@RequestParam int companyid,@RequestParam int jobid) {
	return companyService.companyJobActiveStatus(companyid,jobid);
}








}
















