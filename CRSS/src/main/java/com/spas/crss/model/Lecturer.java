package com.spas.crss.model;

import java.util.ArrayList;
import java.util.List;

public class Lecturer {
    private String lecturerId;
    private String name;
    private String email;
    private String password;
    private String department;
    private List<Course> assignedCourses;
    private boolean confirmedAssignment;

    public Lecturer(String lecturerId, String name, String email, String password, String department) {
        this.lecturerId = lecturerId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.department = department;
        this.assignedCourses = new ArrayList<>();
        this.confirmedAssignment = false;
    }

    public String getLecturerId() { return lecturerId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getDepartment() { return department; }
    public List<Course> getAssignedCourses() { return assignedCourses; }
    public boolean isConfirmedAssignment() { return confirmedAssignment; }

    public void setPassword(String password) { this.password = password; }
    public void setConfirmedAssignment(boolean confirmed) { this.confirmedAssignment = confirmed; }

    public void addCourse(Course course) {
        if (!assignedCourses.contains(course)) {
            assignedCourses.add(course);
        }
    }

    public void removeCourse(Course course) {
        assignedCourses.remove(course);
    }

    public List<Course> viewAssignedCourses() {
        return new ArrayList<>(assignedCourses);
    }

    @Override
    public String toString() {
        return lecturerId + " - " + name + " (" + department + ")";
    }
}
