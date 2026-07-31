package com.tka.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.PatientDao;
import com.tka.entity.Patient;

@Service
public class PatientService {

	@Autowired
	
	PatientDao dao;
	public String insertData(Patient p) {
		String msg=dao.insertData(p);
		return msg;
		
	}
	public String deleteData(String id) {
		String msg=dao.deleteData(id);
		return msg;
	}
	
	public String updateData(Patient p , String id) {
		String msg=dao.updateData(p , id);
		return msg;
		
	}
	public Patient getSingleData(String id) {
		Patient pp=dao.getSingleData(id);
		return pp;
		
	}
	public List<Patient> getAllData() {
		List<Patient> ll=dao.getAllData();
		return ll;
	}
	
}
