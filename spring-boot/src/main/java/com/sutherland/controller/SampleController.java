package com.sutherland.controller;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController

@RequestMapping("/sample")

public class SampleController {
	
	@GetMapping
	
	public String welcome() {
		return "Welocme to springboot";
	}
	
	@GetMapping("/getreq")
	public String anotherGet() {
		return "another get request";
	}
	
	@PostMapping
	
	public String postMethod() {
		return "this is the post method";
	}
	
	@PutMapping
	public String putMethod() {
		return "this is the put method";
	}
	
	@DeleteMapping
	
	public String deleteMethod() {
		return "this is the deleted method";
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
