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

import com.tka.entity.Job;
import com.tka.service.JobService;

@RestController
@RequestMapping("/jobs")
public class JobController {

	@Autowired
	JobService service;

	@PostMapping("/register")
	public String insertData(@RequestBody Job j ) {
		String msg = service.insertData(j);
		return msg;
	}

	@DeleteMapping("dltData/{id}")
	public String deleteData(@PathVariable Long id) {
		String msg = service.deleteData(id);
		return msg;
	}

	@PutMapping("/update/{id}")
	public String updateData(@RequestBody Job o, @PathVariable Long id) {
		String msg = service.updateData(o, id);
		return msg;
	}

	@GetMapping("/getSingleRecord")
	public Job getSingleRecord(@RequestParam Long id) {
		Job oo = service.getSingleData(id);
		return oo;
	}

	@GetMapping("/getAllRecord")
	public List<Job> getAllRecord() {
		List<Job> list = service.getAllData();
		return list;
	}

}