package com.jobportal.controller;

import java.io.IOException;


import com.jobportal.dao.UserDao;
import com.jobportal.model.User;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {

    protected void doPost(HttpServletRequest request,
            HttpServletResponse response)
            throws IOException {

        User user = new User();

        user.setName(request.getParameter("name"));
        user.setEmail(request.getParameter("email"));
        user.setPassword(request.getParameter("password"));

        UserDao dao = new UserDao();

        if(dao.register(user)) {

            response.sendRedirect("login.jsp");

        } else {

            response.sendRedirect("error.jsp");
        }
    }
}