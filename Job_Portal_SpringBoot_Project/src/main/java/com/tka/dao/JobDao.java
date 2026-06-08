package com.tka.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.entity.Job;

@Repository
public class JobDao {

	@Autowired
	SessionFactory factory;
	
	public String insertData(Job j) {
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
		
		Job jj = ss.get(Job.class, id);
		ss.remove(jj);
		tr.commit();
		ss.close();
		return "Data is Deleted......!";
		
	}
	
	public String updateData(Job j ,long id) {
		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();
		
		Job jj = ss.get(Job.class, id);
	
		jj.setCompany(jj.getCompany());
		jj.setLocation(jj.getLocation());
		jj.setSalary(jj.getSalary());
		jj.setTitle(jj.getTitle());
		ss.merge(jj);
		tr.commit();
		ss.close();
		return "Data is Updated......!";
		
	}
	
	public Job getSingleData(Long id) {
		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();

		String hqlQuery = "from Job where id=:id";

		Query<Job> query = ss.createQuery(hqlQuery, Job.class);
		query.setParameter("id", id);
		Job jj = query.getSingleResult();

		tr.commit();
		ss.close();

		return jj;

	}
	public List<Job> getAllData() {
		Session ss = factory.openSession();
		Transaction tr = ss.beginTransaction();
		
		
	
		String hqlQuery = "from Job ";
		Query <Job> query = ss.createQuery(hqlQuery , Job.class);
	

		List<Job> list = query.getResultList();
		
		tr.commit();
		ss.close();
		return list ;
		
	}
}
