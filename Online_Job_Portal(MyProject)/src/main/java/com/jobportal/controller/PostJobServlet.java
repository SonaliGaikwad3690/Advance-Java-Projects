package com.jobportal.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;


import com.jobportal.utility.DBConnection;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/postjob")
public class PostJobServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "insert into jobs(job_title,company_name,location) values(?,?,?)");

            ps.setString(1,
                    request.getParameter("jobTitle"));

            ps.setString(2,
                    request.getParameter("companyName"));

            ps.setString(3,
                    request.getParameter("location"));

            ps.executeUpdate();

            response.sendRedirect("jobsuccess.jsp");

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}