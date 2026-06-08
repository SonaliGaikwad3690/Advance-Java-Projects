package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tka.entity.Applicant;
import com.tka.entity.Job;
import com.tka.service.ApplicantService;
import com.tka.service.JobService;

@RestController
@RequestMapping("/applicants")
public class ApplicantController {

	@Autowired
	ApplicantService service;

	@PostMapping("/register")
	public String insertData(@RequestBody Applicant a ) {
		String msg = service.insertData(a);
		return msg;
	}

	@DeleteMapping("dltData/{id}")
	public String deleteData(@PathVariable Long id) {
		String msg = service.deleteData(id);
		return msg;
	}

	@PutMapping("/update/{id}")
	public String updateData(@RequestBody Applicant a, @PathVariable Long id) {
		String msg = service.updateData(a, id);
		return msg;
	}

	@GetMapping("/getSingleRecord")
	public Applicant getSingleRecord(@RequestParam Long id) {
		Applicant aa = service.getSingleData(id);
		return aa;
	}

	@GetMapping("/getAllRecord")
	public List<Applicant> getAllRecord() {
		List<Applicant> list = service.getAllData();
		return list;
	}

}