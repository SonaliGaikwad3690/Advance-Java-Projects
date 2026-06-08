package com.tka.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.ApplicantDao;
import com.tka.dao.ApplicationDao;
import com.tka.entity.Applicant;
import com.tka.entity.JobApplication;

@Service
public class ApplicationService {

	@Autowired
	ApplicationDao dao;

	public String insertData(JobApplication j) {
		String msg = dao.insertData(j);
		return msg;

	}

	public String deleteData(Long id) {
		String msg = dao.deletetData(id);
		return msg;

	}

	public String updateData(JobApplication j, Long id) {
		String msg = dao.updateData(j, id);
		return msg;

	}

	public JobApplication getSingleData(Long id) {
		JobApplication aa = dao.getSingleData(id);
		return aa;

	}

	public List<JobApplication> getAllData() {
		List<JobApplication> list = (List<JobApplication>) dao.getAllData();
		return list;

	}


}
