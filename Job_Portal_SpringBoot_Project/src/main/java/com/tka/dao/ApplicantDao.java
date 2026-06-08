package com.tka.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.entity.Applicant;
import com.tka.entity.Job;

@Repository
public class ApplicantDao {

	@Autowired
	SessionFactory factory;
	
	public String insertData(Applicant a) {
		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();
		
		ss.persist(a);
		tr.commit();
		ss.close();
		return "Data is Inserted......!";
		
	}
	
	public String deletetData(long id) {
		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();
		
		Applicant aa = ss.get(Applicant.class, id);
		ss.remove(aa);
		tr.commit();
		ss.close();
		return "Data is Deleted......!";
		
	}
	
	public String updateData(Applicant a ,long id) {
		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();
		
		Applicant aa = ss.get(Applicant.class, id);
	
		aa.setEmail(aa.getEmail());
		aa.setMobile(aa.getMobile());
		aa.setName(aa.getName());
		aa.setResumePath(aa.getResumePath());
		ss.merge(aa);
		tr.commit();
		ss.close();
		return "Data is Updated......!";
		
	}
	
	public Applicant getSingleData(Long id) {
		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();

		String hqlQuery = "from Applicant where id=:id";

		Query<Applicant> query = ss.createQuery(hqlQuery, Applicant.class);
		query.setParameter("id", id);
		Applicant aa = (Applicant) query.getSingleResult();

		tr.commit();
		ss.close();

		return aa;

	}
	public List<Applicant> getAllData() {
		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();
		
		
	
		String hqlQuery = "from Applicant ";
		Query <Applicant> query = ss.createQuery(hqlQuery , Applicant.class);
	

		List<Applicant> list = query.getResultList();
		
		tr.commit();
		ss.close();
		return list ;
		
	}
}
