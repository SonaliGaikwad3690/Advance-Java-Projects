import axios from "axios";
import React, { useEffect, useState } from "react";

const Form = ({ added, addUpdate }) => {

  const [form, setForm] = useState({
    id: "",
    customerName: "",
    foodItem: "",
    quantity: "",
    totalPrice: "",
    status: ""
  });

  const handleChange = (e) => {
    const { name, value } = e.target;
    setForm({ ...form, [name]: value });
  };

  useEffect(() => {
    if (addUpdate) {
      setForm(addUpdate);
    }
  }, [addUpdate]);

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      if (addUpdate) {
        await axios.put(`http://localhost:9093/orders/update/${form.id}`, form);
        console.log("Order Updated Successfully...!");
      } else {
        await axios.post("http://localhost:9093/orders/register", form);
        console.log("Order Added Successfully...!");
      }

      added();

      setForm({
        id: "",
        customerName: "",
        foodItem: "",
        quantity: "",
        totalPrice: "",
        status: ""
      });

    } catch (error) {
      console.error("Error:", error);
    }
  };

  return (
    <div>
      <center>
        <h1>Form</h1>
        <h2>{addUpdate ? "Update Order" : "Add Order"}</h2>

        <form onSubmit={handleSubmit}>
          Id:
          <input
            type="text"
            name="id"
            value={form.id}
            onChange={handleChange}
          />
          <br />

          Customer Name:
          <input
            type="text"
            name="customerName"
            value={form.customerName}
            onChange={handleChange}
          />
          <br />

          Food Item:
          <input
            type="text"
            name="foodItem"
            value={form.foodItem}
            onChange={handleChange}
          />
          <br />

          Quantity:
          <input
            type="text"
            name="quantity"
            value={form.quantity}
            onChange={handleChange}
          />
          <br />

          Total Price:
          <input
            type="text"
            name="totalPrice"
            value={form.totalPrice}
            onChange={handleChange}
          />
          <br />

          Status:
          <input
            type="text"
            name="status"
            value={form.status}
            onChange={handleChange}
          />
          <br /><br />

          <button type="submit">
            {addUpdate ? "Update Order" : "Add Order"}
          </button>
        </form>
      </center>
    </div>
  );
};

export default Form;
