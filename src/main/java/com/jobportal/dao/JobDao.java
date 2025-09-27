package com.jobportal.dao;

import com.jobportal.model.Job;
import com.jobportal.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class JobDao {

    // Save a job into the database
    public boolean save(Job job) {
        String sql = "INSERT INTO jobs (title, company, location, description, salary, posted_by) VALUES (?, ?, ?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            // Logging for debugging
            System.out.println("Inserting job:");
            System.out.println("Title: " + job.getTitle());
            System.out.println("Company: " + job.getCompany());
            System.out.println("Location: " + job.getLocation());
            System.out.println("Description: " + job.getDescription());
            System.out.println("Salary: " + job.getSalary());
            System.out.println("Posted By: " + job.getPostedBy());

            // Setting parameters
            ps.setString(1, job.getTitle());
            ps.setString(2, job.getCompany());
            ps.setString(3, job.getLocation());
            ps.setString(4, job.getDescription());
            ps.setString(5, job.getSalary());
            ps.setInt(6, job.getPostedBy());

            // Execute insert
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            System.err.println("Error saving job: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Fetch all jobs
    public List<Job> findAll() {
        List<Job> jobs = new ArrayList<>();
        String sql = "SELECT j.*, u.name AS poster_name FROM jobs j LEFT JOIN users u ON j.posted_by = u.id ORDER BY j.id DESC";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setTitle(rs.getString("title"));
                job.setCompany(rs.getString("company"));
                job.setLocation(rs.getString("location"));
                job.setDescription(rs.getString("description"));
                job.setSalary(rs.getString("salary"));
                job.setPostedBy(rs.getInt("posted_by"));
                job.setPosterName(rs.getString("poster_name"));

                jobs.add(job);
            }

        } catch (SQLException e) {
            System.err.println("Error fetching jobs: " + e.getMessage());
            e.printStackTrace();
        }

        return jobs;
    }

    // Find a job by ID
    public Job findById(int jobId) {
        String sql = "SELECT j.*, u.name AS poster_name FROM jobs j LEFT JOIN users u ON j.posted_by = u.id WHERE j.id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, jobId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                Job job = new Job();
                job.setId(rs.getInt("id"));
                job.setTitle(rs.getString("title"));
                job.setCompany(rs.getString("company"));
                job.setLocation(rs.getString("location"));
                job.setDescription(rs.getString("description"));
                job.setSalary(rs.getString("salary"));
                job.setPostedBy(rs.getInt("posted_by"));
                job.setPosterName(rs.getString("poster_name"));
                return job;
            }

        } catch (SQLException e) {
            System.err.println("Error finding job: " + e.getMessage());
            e.printStackTrace();
        }

        return null;
    }

    // Apply to a job
    public boolean applyToJob(int userId, int jobId, String coverLetter) {
        String sql = "INSERT INTO applications (user_id, job_id, cover_letter, applied_at) VALUES (?, ?, ?, NOW())";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, jobId);
            ps.setString(3, coverLetter);

            return ps.executeUpdate() > 0;

        } catch (SQLException e) {
            System.err.println("Error applying to job: " + e.getMessage());
            e.printStackTrace();
            return false;
        }
    }

    // Check if a user has already applied
    public boolean hasApplied(int userId, int jobId) {
        String sql = "SELECT COUNT(*) FROM applications WHERE user_id = ? AND job_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, userId);
            ps.setInt(2, jobId);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                return rs.getInt(1) > 0;
            }

        } catch (SQLException e) {
            System.err.println("Error checking application: " + e.getMessage());
            e.printStackTrace();
        }

        return false;
    }
}