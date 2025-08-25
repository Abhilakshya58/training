package com.sutherland.loanapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sutherland.loanapp.entity.LoanApp;
import com.sutherland.loanapp.service.LoanAppService;

@RestController
@RequestMapping("/loanapply")


public class LoanAppController {
	
	@Autowired
	LoanAppService service;
	
	@PostMapping
	public ResponseEntity<String> applyLoan(@org.springframework.web.bind.annotation.RequestBody LoanApp loan){
		service.applyLoan(loan);
		return new ResponseEntity<String>("inserted",HttpStatus.OK);
	}
	
	
	@GetMapping
	public ResponseEntity<List<LoanApp>> getAll(){
		List<LoanApp> list = service.getAll();
		return new ResponseEntity<List<LoanApp>>(list,HttpStatus.OK);
	}

}
