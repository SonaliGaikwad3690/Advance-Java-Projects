package com.jobportal.controller;

import java.io.IOException;


import com.jobportal.dao.UserDao;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException, IOException {

        String email = request.getParameter("email");
        String password = request.getParameter("password");

        UserDao dao = new UserDao();

        boolean status = dao.login(email, password);

        if(status) {

            response.sendRedirect("dashboard.jsp");

        } else {

            response.sendRedirect("loginerror.jsp");
        }
    }
}