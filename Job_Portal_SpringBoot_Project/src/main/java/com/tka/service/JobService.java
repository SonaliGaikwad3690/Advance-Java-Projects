package com.tka.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tka.dao.JobDao;

import com.tka.entity.Job;


@Service
public class JobService {

	@Autowired
	JobDao dao;

	public String insertData(Job j) {
		String msg = dao.insertData(j);
		return msg;

	}

	public String deleteData(Long id) {
		String msg = dao.deletetData(id);
		return msg;

	}

	public String updateData(Job o, Long id) {
		String msg = dao.updateData(o, id);
		return msg;

	}

	public Job getSingleData(Long id) {
		Job jj = dao.getSingleData(id);
		return jj;

	}

	public List<Job> getAllData() {
		List<Job> list = dao.getAllData();
		return list;

	}

}