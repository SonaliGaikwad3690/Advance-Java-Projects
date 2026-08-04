import axios from "axios";
import React, { useEffect, useState } from "react";

const Data =({refresh,handleUpdate})=>{

    const[jobs,setJobs]=useState([]);
 
    useEffect(()=>{
        loadJobs();
    }, [refresh])

    const loadJobs=async()=>{
        const {data}=await axios.get('http://localhost:8085/jobs/getAllData')
        setJobs(data)
        console.log("Data Loaded Successfully");
    }

    const handleDelete=async(id)=>{
        await axios.delete(`http://localhost:8085/jobs/delete/${id}`)
        loadJobs(); // Refresh the job list after deletion
        console.log("Job Deleted Successfully");
    }

    return(
        <div>
            <center>
                <h2>Online Job Portal Data</h2>
                <table border='2'>
                    <thead>
                    <tr>
                        <th>Id</th>
                        <th>Title</th>
                        <th>Company</th>
                        <th>Location</th>
                        <th>Salary</th>
                        <th>Description</th>
                        <th>Actions</th>
                    </tr>
                    </thead>
                    <tbody>
                        {
                            jobs.map((j)=>(
                                <tr key={j.id}>
                                    <td>{j.id}</td>
                                    <td>{j.title}</td>
                                    <td>{j.company}</td>
                                    <td>{j.location}</td>
                                    <td>{j.salary}</td>
                                    <td>{j.description}</td>
                                    <td>
                                        <button onClick={()=>handleDelete(j.id)}>Delete</button>
                                        <button onClick={()=>handleUpdate(j)}>Update</button>
                                    </td>
                                </tr>
                            ))
                        }

                    </tbody>
                </table>

            </center>
        </div>
    )
}
 export default Data
