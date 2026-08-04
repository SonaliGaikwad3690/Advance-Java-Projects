import React, { useEffect, useState } from "react";
import axios from 'axios'
const JobForm=({added,addUpdate})=>{
   
    const [form , setForm]=useState({"id":'', "title":'', "company":'', "location":'', "salary":'', "description":''})

    const handleChange=(e)=>{
        const{name,value}=e.target;
        setForm({...form,[name]:value});
    }

    useEffect(()=>{
        if(addUpdate){
            setForm(addUpdate);}
           },[addUpdate]);

    const handleSubmit=async(e)=>{
        e.preventDefault();
        if(addUpdate){
           await axios.put(`http://localhost:8085/jobs/update/${form.id}`,form);
           console.log("Job Updated Successfully");
        }else{
          await axios.post('http://localhost:8085/jobs/register',form);
          console.log("Job Added Successfully");
        }
        added();
        setForm({"id":'', "title":'', "company":'', "location":'', "salary":'', "description":''});
    }

     return(
       <div>
       <center>
          <h2>Job Application</h2>

           <form onSubmit={handleSubmit}>
            <h2>{addUpdate ? 'Update Job' : 'Add Job'}</h2>
            Id:<input type="text" name="id" value={form.id} onChange={handleChange} required></input><br></br>
            Title:<input type="text" name="title" value={form.title} onChange={handleChange} required></input><br></br>
            Company:<input type="text" name="company" value={form.company} onChange={handleChange} required></input><br></br>
            Location:<input type="text" name="location" value={form.location} onChange={handleChange} required></input><br></br>
            Salary:<input type="text" name="salary" value={form.salary} onChange={handleChange} required></input><br></br>
            Description:<input type="text" name="description" value={form.description} onChange={handleChange} required></input><br></br>

            <button type="submit">{addUpdate ? 'Update Job' : 'Add Job'}</button>

          </form>
      </center>
    </div>
  );
};

export default JobForm;
