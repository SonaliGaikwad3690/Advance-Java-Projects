package com.jobportal.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;

import com.jobportal.model.User;
import com.jobportal.utility.DBConnection;

public class UserDao {

    public boolean register(User user) {

        boolean status = false;

        try {

            Connection con = DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "insert into users(name,email,password) values(?,?,?)");

            ps.setString(1, user.getName());
            ps.setString(2, user.getEmail());
            ps.setString(3, user.getPassword());

            int i = ps.executeUpdate();

            if(i > 0) {
                status = true;
            }

        } catch(Exception e) {
            e.printStackTrace();
        }

        return status;
    }

	public boolean login(String email, String password) {
		// TODO Auto-generated method stub
		return false;
	}
}