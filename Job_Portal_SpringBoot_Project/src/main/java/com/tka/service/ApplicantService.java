package com.tka.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.ApplicantDao;
import com.tka.dao.JobDao;
import com.tka.entity.Applicant;
import com.tka.entity.Job;

@Service
public class ApplicantService {

	@Autowired
	ApplicantDao dao;

	public String insertData(Applicant a) {
		String msg = dao.insertData(a);
		return msg;

	}

	public String deleteData(Long id) {
		String msg = dao.deletetData(id);
		return msg;

	}

	public String updateData(Applicant a, Long id) {
		String msg = dao.updateData(a, id);
		return msg;

	}

	public Applicant getSingleData(Long id) {
		Applicant aa = dao.getSingleData(id);
		return aa;

	}

	public List<Applicant> getAllData() {
		List<Applicant> list = (List<Applicant>) dao.getAllData();
		return list;

	}

}
