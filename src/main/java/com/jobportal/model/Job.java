package com.jobportal.model;

public class Job {
    private int id;
    private String title;
    private String company;
    private String location;
    private String description;
    private String salary;
    private int postedBy;
    private String posterName;
    private boolean applied;  // Track if current user has applied

    public Job() {}

    // Constructor for full initialization (optional, for convenience)
    public Job(int id, String title, String company, String location, String description, String salary, int postedBy, String posterName) {
        this.id = id;
        this.title = title;
        this.company = company;
        this.location = location;
        this.description = description;
        this.salary = salary;
        this.postedBy = postedBy;
        this.posterName = posterName;
        this.applied = false;
    }

    // Getters and Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCompany() { return company; }
    public void setCompany(String company) { this.company = company; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getSalary() { return salary; }
    public void setSalary(String salary) { this.salary = salary; }

    public int getPostedBy() { return postedBy; }
    public void setPostedBy(int postedBy) { this.postedBy = postedBy; }

    public String getPosterName() { return posterName; }
    public void setPosterName(String posterName) { this.posterName = posterName; }

    public boolean isApplied() { return applied; }
    public void setApplied(boolean applied) { this.applied = applied; }
}