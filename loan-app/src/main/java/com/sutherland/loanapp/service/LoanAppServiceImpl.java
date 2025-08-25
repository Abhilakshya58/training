package com.sutherland.loanapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sutherland.creditscore.entity.CreditScore;
import com.sutherland.loanapp.entity.LoanApp;
import com.sutherland.loanapp.repo.LoanAppRepo;

@Service

public class LoanAppServiceImpl implements LoanAppService {
	
	@Autowired
	LoanAppRepo repo;
	
	@Override
	
	public void applyLoan(LoanApp loan) {
		repo.save(loan);
	}
	
	@Override
	public List<LoanApp> getAll() {
		return repo.findAll();
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
