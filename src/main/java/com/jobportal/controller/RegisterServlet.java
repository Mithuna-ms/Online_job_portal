package com.jobportal.controller;

import com.jobportal.dao.UserDao;
import com.jobportal.model.User;
import com.jobportal.util.DBConnection;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDao userDao;

    @Override
    public void init() {
        userDao = new UserDao();
        DBConnection.testConnection(); // Optional DB check
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String name = request.getParameter("name");
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        String confirmPassword = request.getParameter("confirmPassword");

        System.out.println("Inside RegisterServlet doPost: " + email);
        
        // Basic validation
        if (name == null || name.trim().isEmpty() || 
            email == null || email.trim().isEmpty() || 
            password == null || password.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/pages/register.jsp?error=validation");
            return;
        }

        if (!password.equals(confirmPassword)) {
            response.sendRedirect(request.getContextPath() + "/pages/register.jsp?error=password_mismatch");
            return;
        }

        if (userDao.checkEmailExists(email)) {
            response.sendRedirect(request.getContextPath() + "/pages/register.jsp?error=email_exists");
            return;
        }

        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setPassword(password); // ⚠️ For production, hash this!

        if (userDao.registerUser(user)) {
            response.sendRedirect(request.getContextPath() + "/pages/register.jsp?success=true");
        } else {
            response.sendRedirect(request.getContextPath() + "/pages/register.jsp?error=database");
        }
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        response.sendRedirect(request.getContextPath() + "/pages/register.jsp");
    }
}
