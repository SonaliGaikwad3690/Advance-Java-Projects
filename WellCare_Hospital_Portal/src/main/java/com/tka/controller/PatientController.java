package com.tka.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tka.entity.Patient;
import com.tka.service.PatientService;

@RestController
@RequestMapping("patients")
@CrossOrigin("http://localhost:5175")
public class PatientController {

	@Autowired
	PatientService service;
	
	@PostMapping("/register")
	public String insertData( @RequestBody Patient p) {
		 String msg = service.insertData(p);
		return msg;
		
	}
	
	@DeleteMapping("deleteId/{id}")
	public String deleteData(@PathVariable  String id) {
		String msg = service.deleteData(id);
		return msg;
		
	}
	@PutMapping("/update/{id}")
	public String updateData( @RequestBody Patient p ,@PathVariable String id) {
		String msg = service.updateData(p, id);
		return msg;
		
	}
	
	@GetMapping("/getSingleData")
		public Patient getSingleData(@RequestParam String id) {
		Patient p =service.getSingleData(id);
			return p;
		
	}
	@GetMapping("/getAllData")
	public List<Patient> getAllData(){
		List<Patient> pl = service.getAllData();
		return pl;
	}
	
	
}
