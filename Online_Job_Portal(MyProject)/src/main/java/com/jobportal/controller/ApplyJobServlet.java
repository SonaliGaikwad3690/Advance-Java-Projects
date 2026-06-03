package com.jobportal.controller;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;



import com.jobportal.utility.DBConnection;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/apply")
public class ApplyJobServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        try {

            Connection con =
                    DBConnection.getConnection();

            PreparedStatement ps =
                    con.prepareStatement(
                    "insert into applications(candidate_name,job_title) values(?,?)");

            ps.setString(1,
                    request.getParameter("candidateName"));

            ps.setString(2,
                    request.getParameter("jobTitle"));

            ps.executeUpdate();

            response.sendRedirect("applysuccess.jsp");

        } catch(Exception e) {

            e.printStackTrace();
        }
    }
}