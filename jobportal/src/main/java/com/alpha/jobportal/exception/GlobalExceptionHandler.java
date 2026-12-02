package com.alpha.jobportal.exception;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.validation.FieldError;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.alpha.jobportal.dto.ResponseStructure;

@RestControllerAdvice
public class GlobalExceptionHandler {
@ExceptionHandler(CandidateNotFoundException.class)
public ResponseStructure<String> handleCandidateNotFoundException(){
	ResponseStructure<String> rs=new ResponseStructure<String>();
	rs.setStatuscode(HttpStatus.NOT_FOUND.value());
	rs.setMessage("Candidate Not Found");
	rs.setData("Candidate Not found");
	return rs;
	
}
@ExceptionHandler(CompanyNotFoundException.class)
public ResponseStructure<String> handleCompanyNotFoundException(){
	ResponseStructure<String> rs=new ResponseStructure<String>();
	rs.setStatuscode(HttpStatus.NOT_FOUND.value());
	rs.setMessage("Company Not Found");
	rs.setData("Company Not Found");
	return rs;
}

@ExceptionHandler(JobNotFoundException.class)
public ResponseStructure<String> handleJobNotFoundException(){
	ResponseStructure<String> rs=new ResponseStructure<String>();
	rs.setStatuscode(HttpStatus.NOT_FOUND.value());
	rs.setMessage("Job Not Found");
	rs.setData("job Not Found");
	return rs;
}

@ExceptionHandler(ApplicationNotFoundException.class)
public ResponseStructure<String> handleApplicaionNotFoundException(){
	ResponseStructure<String> rs=new ResponseStructure<String>();
	rs.setStatuscode(HttpStatus.NOT_FOUND.value());
	rs.setMessage("Application Not Found");
	rs.setData("Application Not Found");
	return rs;
}
@ExceptionHandler(MethodArgumentNotValidException.class)
public Map<String, String> handleMethodArgumentNotValidException(MethodArgumentNotValidException ex) {
	List<ObjectError> objecterror=ex.getAllErrors();
	FieldError fielderr;
	Map<String,String> response=new HashMap<String, String>();
	for (ObjectError objectError : objecterror) {
		fielderr=(FieldError)objectError;
		response.put(fielderr.getField(), fielderr.getDefaultMessage());
	}
	return response;
}
}
