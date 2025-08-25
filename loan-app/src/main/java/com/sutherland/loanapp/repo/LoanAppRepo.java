package com.sutherland.loanapp.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.sutherland.loanapp.entity.LoanApp;

@Repository

public interface LoanAppRepo extends JpaRepository<LoanApp, String> {
	
	

}
