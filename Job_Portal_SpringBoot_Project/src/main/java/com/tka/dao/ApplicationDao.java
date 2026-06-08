package com.tka.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.entity.Applicant;
import com.tka.entity.JobApplication;


@Repository
public class ApplicationDao {

	@Autowired
	SessionFactory factory;
	
	public String insertData(JobApplication j) {
		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();
		
		ss.persist(j);
		tr.commit();
		ss.close();
		return "Data is Inserted......!";
		
	}
	
	public String deletetData(long id) {
		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();
		
		JobApplication aa = ss.get(JobApplication.class, id);
		ss.remove(aa);
		tr.commit();
		ss.close();
		return "Data is Deleted......!";
		
	}
	
	public String updateData(JobApplication j ,long id) {
		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();
		
		JobApplication aa = ss.get(JobApplication.class, id);
	
		aa.setJob(aa.getJob());
		aa.setStatus(aa.getStatus());
	    ss.merge(aa);
		tr.commit();
		ss.close();
		return "Data is Updated......!";
		
	}
	
	public JobApplication getSingleData(Long id) {
		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();

		String hqlQuery = "from JobApplication where id=:id";

		Query<JobApplication> query = ss.createQuery(hqlQuery, JobApplication.class);
		query.setParameter("id", id);
		JobApplication aa = (JobApplication) query.getSingleResult();

		tr.commit();
		ss.close();

		return aa;

	}
	public List<JobApplication> getAllData() {
		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();
		
		
	
		String hqlQuery = "from JobApplication ";
		Query <JobApplication> query = ss.createQuery(hqlQuery , JobApplication.class);
	

		List<JobApplication> list = query.getResultList();
		
		tr.commit();
		ss.close();
		return list ;
		
	}
}
