package com.sutherland.loanapp.service;

import java.util.List;

import com.sutherland.loanapp.entity.LoanApp;



public interface LoanAppService {
	
	void applyLoan(LoanApp score);
	List<LoanApp> getAll();

}
