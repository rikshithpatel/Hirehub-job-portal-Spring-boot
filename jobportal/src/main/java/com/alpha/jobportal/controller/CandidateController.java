package com.alpha.jobportal.controller;

import java.util.List;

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

import com.alpha.jobportal.dto.ApplicationDto;
import com.alpha.jobportal.dto.CandidateDto;
import com.alpha.jobportal.dto.ResponseStructure;
import com.alpha.jobportal.dto.Searchjobdto;
import com.alpha.jobportal.dto.UpdateSkillDto;
import com.alpha.jobportal.entity.Application;
import com.alpha.jobportal.entity.Candidate;
import com.alpha.jobportal.entity.Skill;
import com.alpha.jobportal.service.CandidateService;

import jakarta.validation.Valid;

@RestController
public class CandidateController {
@Autowired
private CandidateService candidateService;

@PostMapping("/candidate/reg")
public void registerCandidate(@RequestBody @Valid CandidateDto candidateRegistrationDto) {
	candidateService.registerCadidate(candidateRegistrationDto);
}

@DeleteMapping("/candidate/delete")
public void deleteCandidate(@RequestParam int id) {
	candidateService.deleteCandidate(id);
}

@GetMapping("/candidate/find")
public Candidate findCandidate(@RequestParam int id) {
	return candidateService.candidatefindById(id);
	
}
@GetMapping("/candidate/job/find")
public ResponseStructure<List<Searchjobdto>> skillSearch(@RequestParam String skey){
	return candidateService.skillSearchbyskey(skey);
}
@PostMapping("/candidate/job/apply")
public ResponseStructure<ApplicationDto> candidateApplyJob(@RequestParam int candidateid,@RequestParam int jobid){
	return candidateService.applyCandidateJob(candidateid,jobid);
}
@PatchMapping("/candidate/application/withdraw")
public ResponseStructure<ApplicationDto> candidateApplicationWithdraw(@RequestParam int candidateid,@RequestParam int applicationid){
	return candidateService.candiApplicationWithdraw(candidateid,applicationid);
}


@GetMapping("/candidate/application/checkstatus")
public ResponseStructure<ApplicationDto> candidateApplicationStatus(@RequestParam int candidateid,@RequestParam int Applicationid) {
	return candidateService.candidateApplicationCheckStatus(candidateid,Applicationid);
}

@GetMapping("/candidate/getapplications")
public ResponseStructure<List<Application>> candidateApplication(@RequestParam int candidateid){
	return candidateService.candidateApplicationList(candidateid);
}

@PutMapping("/candidate/update/{id}")
public ResponseStructure<Candidate> updateCandidate(@PathVariable int candidateid, @RequestParam CandidateDto candidate){
	return candidateService.updateCandidateDetails(candidateid,candidate);
}

@PostMapping("candidate/{id}/skill")
public ResponseStructure<Candidate> UpdateSkills(@PathVariable("id") int candidateid,@Valid @RequestParam UpdateSkillDto skill){
	return candidateService.updateCandidateSkills(candidateid,skill);
}
@DeleteMapping("candidate/{id}/skill/{skillid}")
public void deleteSkillbyCandidate(@RequestParam int candidateid,@RequestParam int skillid) {
	 candidateService.deleteSkillByCandidateid(candidateid,skillid);
}

@GetMapping("candidate/{id}/skill")
public ResponseStructure<List<Skill>> getcandidateSkills(@RequestParam int candidateid){
	return candidateService.candidateGetSkills(candidateid);
}
@GetMapping("candidate/{id}/application/history")
public ResponseStructure<List<Application>> getcandidateApplications(@RequestParam int candidateid){
	return candidateService.getApplicationsHistory(candidateid);
}

}
