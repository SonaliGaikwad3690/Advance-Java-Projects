package com.tka.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class JobApplication {

	   @Id
	    @GeneratedValue(strategy = GenerationType.IDENTITY)
	    private Long id;

	    private String status;

	    @ManyToOne
	    @JoinColumn(name = "job_id")
	    private Job job;

	    @ManyToOne
	    @JoinColumn(name = "applicant_id")
	    private Applicant applicant;

		public JobApplication() {
			super();
			// TODO Auto-generated constructor stub
		}

		public JobApplication(Long id, String status, Job job, Applicant applicant) {
			super();
			this.id = id;
			this.status = status;
			this.job = job;
			this.applicant = applicant;
		}

		public Long getId() {
			return id;
		}

		public void setId(Long id) {
			this.id = id;
		}

		public String getStatus() {
			return status;
		}

		public void setStatus(String status) {
			this.status = status;
		}

		public Job getJob() {
			return job;
		}

		public void setJob(Job job) {
			this.job = job;
		}

		public Applicant getApplicant() {
			return applicant;
		}

		public void setApplicant(Applicant applicant) {
			this.applicant = applicant;
		}

		@Override
		public String toString() {
			return "JobApplication [id=" + id + ", status=" + status + ", job=" + job + ", applicant=" + applicant
					+ "]";
		}
	    
	    
}
