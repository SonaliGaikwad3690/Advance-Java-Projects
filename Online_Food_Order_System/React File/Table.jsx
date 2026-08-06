import React, { useEffect, useState } from "react";
import axios from "axios";

const Table = ({ refresh, handleUpdate }) => {
  const [orders, setOrders] = useState([]);

  useEffect(() => {
    loadOrders();
  }, [refresh]);

  const loadOrders = async () => {
    try {
      const { data } = await axios.get(
        "http://localhost:9093/orders/getAllRecord"
      );
      setOrders(data);
      console.log("Orders Fetched Successfully...!");
    } catch (error) {
      console.error(error);
    }
  };

  const handleDelete = async (id) => {
    try {
      await axios.delete(`http://localhost:9093/orders/delete/${id}`);
      console.log("Order Deleted Successfully...!");
      loadOrders();
    } catch (error) {
      console.error(error);
    }
  };

  return (
    <div>
      <center>
        <h1>Table</h1>

        <table border="2">
          <thead>
            <tr>
              <th>Customer Name</th>
              <th>Food Item</th>
              <th>Quantity</th>
              <th>Total Price</th>
              <th>Status</th>
              <th>Actions</th>
            </tr>
          </thead>

          <tbody>
            {orders.map((o) => (
              <tr key={o.id}>
                <td>{o.customerName}</td>
                <td>{o.foodItem}</td>
                <td>{o.quantity}</td>
                <td>{o.totalPrice}</td>
                <td>{o.status}</td>
                <td>
                  <button onClick={() => handleDelete(o.id)}>
                    Delete
                  </button>

                  <button onClick={() => handleUpdate(o)}>
                    Update
                  </button>
                </td>
              </tr>
            ))}
          </tbody>
        </table>
      </center>
    </div>
  );
};

export default Table;
