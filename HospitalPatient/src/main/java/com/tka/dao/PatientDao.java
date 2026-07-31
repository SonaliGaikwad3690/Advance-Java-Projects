package com.tka.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.tka.entity.Patient;

@Repository
public class PatientDao {

	@Autowired
	SessionFactory factory;
	
	public String insertData(Patient p) {
		
		Session ss =factory.openSession();
		
		Transaction tr = ss.beginTransaction();
		System.out.println(p);
		ss.persist(p);
		tr.commit();
		ss.close();
		
		
		return "Data Inserted...!";
	}
	
	public String deleteData(String id) {
		Session ss = factory.openSession();
		Transaction tr =ss.beginTransaction();
		
		Patient p =ss.get(Patient.class, id);
		
		ss.remove(p);
		ss.close();
		tr.commit();
		return "Data Deleted....!";
		
		
	}
	public String updateData( Patient p ,String id) {
		Session ss = factory.openSession();
		Transaction tr =ss.beginTransaction();
		
		Patient pp =ss.get(Patient.class, id);
		pp.setAge(pp.getAge());
		pp.setName(pp.getName());
		pp.setMobileNum(pp.getMobileNum());
		pp.setEmail(pp.getEmail());
		pp.setGender(pp.getGender());
		pp.setDoctorName(pp.getDoctorName());
		pp.setDepartment(pp.getDepartment());
		
		ss.merge(p);
		ss.close();
		tr.commit();
		
		return "Data Updated....!";
		
	}
	
	public Patient getSingleData(String id) {
		Session ss = factory.openSession();
		Transaction tr =ss.beginTransaction();
		
	String hqlQuery ="from Patient where id=:id";
	  Query<Patient> query = ss.createQuery(hqlQuery , Patient.class);
	  query.setParameter("id", id);
	  Patient pp = query.getSingleResult();
	  ss.close();
	  tr.commit();
		return pp;
		
	}
	
	public List<Patient> getAllData(){
		Session ss = factory.openSession();
		Transaction tr =ss.beginTransaction();
		
		String hqlQuery ="from Patient";
		Query <Patient> query= (Query<Patient>) ss.createQuery(hqlQuery, Patient.class);
		List<Patient> lp = query.getResultList();
		
		return lp ;
	}
}
