package com.jobportal.controller;

import com.jobportal.dao.UserDao;
import com.jobportal.model.User;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private UserDao userDao;

    public void init() {
        userDao = new UserDao();
        System.out.println("LoginServlet initialized successfully");
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String email = request.getParameter("email");
        String password = request.getParameter("password");
        
        System.out.println("Login attempt for: " + email);
        
        // Basic validation
        if (email == null || email.trim().isEmpty() || password == null || password.isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp?error=validation");
            return;
        }
        
        User user = userDao.login(email, password);
        
        if (user != null) {
            // Login successful - create session
            HttpSession session = request.getSession();
            session.setAttribute("user", user);
            session.setAttribute("userId", user.getId()); // Store user ID for database operations
            session.setAttribute("userEmail", user.getEmail());
            session.setAttribute("userName", user.getName());
            
            // Set session timeout to 30 minutes
            session.setMaxInactiveInterval(30 * 60);
            
            System.out.println("Login successful for user ID: " + user.getId() + ", Email: " + email);
            
            // Redirect to job list page
            response.sendRedirect(request.getContextPath() + "/jobs");
        } else {
            // Login failed
            System.out.println("Login failed for: " + email);
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp?error=invalid");
        }
    }
    
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Check if user is already logged in
        HttpSession session = request.getSession(false);
        if (session != null && session.getAttribute("user") != null) {
            // User is already logged in, redirect to jobs page
            response.sendRedirect(request.getContextPath() + "/jobs");
            return;
        }
        
        // Redirect to login page
        response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
    }
}
