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
import com.tka.entity.JobApplication;
import com.tka.service.ApplicationService;

@RestController
@RequestMapping("/applicantions")
public class ApplicationController {

	@Autowired
	ApplicationService service;

	@PostMapping("/apply")
	public String insertData(@RequestBody JobApplication j) {
		String msg = service.insertData(j);
		return msg;
	}

	@DeleteMapping("dltData/{id}")
	public String deleteData(@PathVariable Long id) {
		String msg = service.deleteData(id);
		return msg;
	}

	@PutMapping("/update/{id}")
	public String updateData(@RequestBody JobApplication j, @PathVariable Long id) {
		String msg = service.updateData(j, id);
		return msg;
	}

	@GetMapping("/getSingleRecord")
	public JobApplication getSingleRecord(@RequestParam Long id) {
		JobApplication aa = service.getSingleData(id);
		return aa;
	}

	@GetMapping("/getAllRecord")
	public List<JobApplication> getAllRecord() {
		List<JobApplication> list = service.getAllData();
		return list;

	}
}
