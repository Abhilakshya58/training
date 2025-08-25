package com.sutherland.loan.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sutherland.loan.entity.LoanDetails;
import com.sutherland.loan.service.LoanDetailsService;

@RestController
@RequestMapping("/loan")
public class LoanDetailsController {
	@Autowired
	LoanDetailsService service;
	
	@PostMapping
	public ResponseEntity<String> applyLoan(
			@RequestBody LoanDetails details) {
		int id = service.applyLoan(details);
		return new ResponseEntity<String>("applied.. id : "+id,HttpStatus.OK);
	}
	@GetMapping
	public ResponseEntity<List<LoanDetails>> findAll() {
		return new ResponseEntity<List<LoanDetails>>(service.findAll(),HttpStatus.OK);
	}
	@GetMapping("/status/{loanId}")
	public ResponseEntity<LoanDetails> checkLoanStatus(
					@PathVariable int loanId){
		LoanDetails details = service.checkLoanStatus(loanId);
		return new ResponseEntity<LoanDetails>(details,HttpStatus.OK);
		
	}
	@GetMapping("/verifyloan/{loanId}")
	public ResponseEntity<String> verifyLoan(@PathVariable int loanId){
		String mesg = service.verifyLoan(loanId);
		return new ResponseEntity<String>(mesg,HttpStatus.OK);
	}
}
