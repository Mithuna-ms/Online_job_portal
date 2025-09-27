package com.jobportal.controller;

import com.jobportal.dao.JobDao;
import java.io.IOException;
import java.util.List;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import com.jobportal.model.Job;

@WebServlet("/jobs")  // Maps to http://localhost:8080/JobRealPortal/jobs
public class JobListServlet extends HttpServlet {
    private static final long serialVersionUID = 1L;
    private JobDao jobDao;

    public void init() {
        jobDao = new JobDao();
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        // Get userId for applied checks (must be set during login)
        Integer userIdObj = (Integer) session.getAttribute("userId");
        if (userIdObj == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp?error=no_user_id");
            return;
        }
        int userId = userIdObj.intValue();

        try {
            System.out.println("Debug: Fetching jobs for userId: " + userId);  // Already there
            
            // Fetch all jobs from DAO
            List<Job> jobs = jobDao.findAll();
            
            // Set applied status for each job (using userId)
            for (Job job : jobs) {
                job.setApplied(jobDao.hasApplied(userId, job.getId()));
            }
            
            // Handle messages/errors from redirects (e.g., from apply-job)
            String message = request.getParameter("message");
            String error = request.getParameter("error");
            if (message != null) {
                request.setAttribute("message", message);
            }
            if (error != null) {
                request.setAttribute("error", error);
            }
            
            // Set jobs attribute for JSP
            request.setAttribute("jobs", jobs);
            System.out.println("Debug: Forwarding to /pages/job-list.jsp (jobs count: " + jobs.size() + ")");  // FIXED: job-list.jsp
            request.getRequestDispatcher("/pages/job-list.jsp").forward(request, response);  // FIXED: Correct JSP name
            
        } catch (Exception e) {
            // IMPROVED: More detailed logging
            System.err.println("ERROR in JobListServlet.doGet(): " + e.getClass().getName() + " - " + e.getMessage());
            e.printStackTrace();  // Ensure full trace logs
            request.setAttribute("error", "Server error loading jobs: " + e.getMessage());
            request.getRequestDispatcher("/pages/error.jsp").forward(request, response);
        }
    }

    // Optional: Reuse for POST (e.g., for search/filter in future)
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        doGet(request, response);
    }
}