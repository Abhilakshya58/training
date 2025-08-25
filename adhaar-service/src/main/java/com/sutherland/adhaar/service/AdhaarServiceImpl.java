package com.sutherland.adhaar.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.sutherland.adhaar.entity.Adhaar;
import com.sutherland.adhaar.repo.AdhaarRepo;

@Service
public class AdhaarServiceImpl implements com.sutherland.adhaar.service.AdhaarService {
	
	@Autowired
	private AdhaarRepo repo;
	
	public void addDetails(Adhaar adhaar) {
		repo.save(adhaar);
	}

	@Override
	public List<Adhaar> getAll() {
		return repo.findAll();
	}

	@Override
	public Adhaar getAdhaarByAdhaar(int adhaar) {
		Optional<Adhaar> ad = repo.findById(adhaar);
		return ad.orElseThrow(() -> new RuntimeException("Adhaar not found"));
	}

	public static void main(String[] args) {
		// Spring Boot app startup logic if needed
	}
}
