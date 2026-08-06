import React, { useState } from "react";
import "./App.css";
import Form from "./Form";
import Table from "./Table";

const App = () => {
  const [refresh, setRefresh] = useState(0);
  const [edit, setEdit] = useState(null);

  return (
    <div className="App">
      <Form
        added={() => setRefresh(refresh + 1)} addUpdate={edit} />
        <Table refresh={refresh} handleUpdate={setEdit} />
    </div>
  );
};

export default App;
