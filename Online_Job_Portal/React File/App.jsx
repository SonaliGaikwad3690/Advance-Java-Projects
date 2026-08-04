import React, { useState } from 'react'
import './App.css'
import Data from './Data'
import JobForm from './JobForm'
import axios from 'axios'
const App = ()=>{ 

  const [edit,setEdit] = useState(null);
  const[refresh,setRefresh] = useState(0);
  return (
    <div>
      <center>
       
      <h1>Welcome To Online-Job-Portal</h1>
      <Data refresh={refresh} handleUpdate={setEdit} />
      <JobForm added={() => setRefresh(refresh + 1)} addUpdate={edit} />
       </center>
      
    </div>
  )
}

export default App
