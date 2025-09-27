package com.jobportal.controller;

import com.jobportal.dao.JobDao;
import com.jobportal.model.Job;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/post-job")
public class JobPostServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private JobDao jobDao;

    public void init() {
        jobDao = new JobDao();
        System.out.println("JobPostServlet initialized");
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Check if user is logged in
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }
        
        // Forward to post job page
        request.getRequestDispatcher("/pages/post-job.jsp").forward(request, response);
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        // Check if user is logged in
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }
        
        String title = request.getParameter("title");
        String company = request.getParameter("company");
        String location = request.getParameter("location");
        String description = request.getParameter("description");
        int postedBy = (Integer) session.getAttribute("userId");
        
        System.out.println("Job post attempt: " + title + " by user ID: " + postedBy);
        
        // Basic validation
        if (title == null || title.trim().isEmpty() || 
            company == null || company.trim().isEmpty() || 
            location == null || location.trim().isEmpty() || 
            description == null || description.trim().isEmpty()) {
            response.sendRedirect(request.getContextPath() + "/post-job?error=validation");
            return;
        }
        
        // Create job object
        Job job = new Job();
        job.setTitle(title);
        job.setCompany(company);
        job.setLocation(location);
        job.setDescription(description);
        job.setPostedBy(postedBy);
        job.setSalary("$80,000 - $120,000"); // Default salary
        
        // Save job
        if (jobDao.save(job)) {
            System.out.println("Job posted successfully: " + title);
            response.sendRedirect(request.getContextPath() + "/jobs?message=job_posted");
        } else {
            System.err.println("Failed to post job: " + title);
            response.sendRedirect(request.getContextPath() + "/post-job?error=database");
        }
    }
}