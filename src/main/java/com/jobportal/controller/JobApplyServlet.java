package com.jobportal.controller;

import com.jobportal.dao.JobDao;
import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/apply-job")  // Keep this for job applications
public class JobApplyServlet extends HttpServlet {  // Renamed from JobListServlet
    private static final long serialVersionUID = 1L;
    private JobDao jobDao;

    public void init() {
        jobDao = new JobDao();
    }

    // Add doGet to handle direct access (e.g., redirect to job list)
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        // Redirect to job list if accessed via GET (applications should be POST-only)
        response.sendRedirect(request.getContextPath() + "/jobs");  // Or wherever your job list is
    }

    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        HttpSession session = request.getSession(false);
        if (session == null || session.getAttribute("user") == null) {
            response.sendRedirect(request.getContextPath() + "/pages/login.jsp");
            return;
        }

        try {
            int jobId = Integer.parseInt(request.getParameter("jobId"));
            int userId = (Integer) session.getAttribute("userId");
            String coverLetter = request.getParameter("coverLetter");

            if (coverLetter == null || coverLetter.trim().isEmpty()) {
                coverLetter = "I am interested in this position and would like to apply.";
            }

            // Check if already applied
            if (jobDao.hasApplied(userId, jobId)) {
                response.sendRedirect(request.getContextPath() + "/jobs?error=already_applied");
                return;
            }

            boolean success = jobDao.applyToJob(userId, jobId, coverLetter);
            
            if (success) {
                response.sendRedirect(request.getContextPath() + "/jobs?message=applied");
            } else {
                response.sendRedirect(request.getContextPath() + "/jobs?error=application_failed");
            }

        } catch (NumberFormatException e) {
            // Log the error properly in production
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/jobs?error=invalid_job_id");
        } catch (Exception e) {
            e.printStackTrace();
            response.sendRedirect(request.getContextPath() + "/jobs?error=server_error");
        }
    }
}