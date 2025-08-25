package com.sutherland.adhaar.controller;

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

import com.sutherland.adhaar.entity.Adhaar;
import com.sutherland.adhaar.service.AdhaarService;


@RestController
@RequestMapping("/adhaar")

public class AdhaarController {
	
	@Autowired
	AdhaarService service;
	
	@PostMapping
	public ResponseEntity<String> addDetails(@RequestBody Adhaar adhaar){
		service.addDetails(adhaar);
		return new ResponseEntity<String>("inserted",HttpStatus.OK);
	}
	@GetMapping
	public ResponseEntity<List<Adhaar>> getAll(){
		List<Adhaar> list = service.getAll();
		return new ResponseEntity<List<Adhaar>>(list,HttpStatus.OK);
	}
	
	@GetMapping("/adhaar/{adhaar}")
	public ResponseEntity<Adhaar> getScoreByPancard(@PathVariable int adhaar){
		Adhaar score = service.getAdhaarByAdhaar(adhaar);
		return new ResponseEntity<Adhaar>(score,HttpStatus.OK);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
