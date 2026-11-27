package com.spas.crss.model;

import java.util.ArrayList;
import java.util.List;

public class Student {
    private String studentId;
    private String name;
    private String email;
    private String password;
    private int maxCredits;
    private int minCredits;
    private List<Registration> registrations;

    public Student(String studentId, String name, String email, String password) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.maxCredits = 24; // default
        this.minCredits = 12; // default
        this.registrations = new ArrayList<>();
    }

    public String getStudentId() { return studentId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public int getMaxCredits() { return maxCredits; }
    public int getMinCredits() { return minCredits; }
    public List<Registration> getRegistrations() { return registrations; }

    public void setMaxCredits(int maxCredits) { this.maxCredits = maxCredits; }
    public void setMinCredits(int minCredits) { this.minCredits = minCredits; }
    public void setPassword(String password) { this.password = password; }

    public void addRegistration(Registration reg) {
        registrations.add(reg);
    }

    public void removeRegistration(Registration reg) {
        registrations.remove(reg);
    }

    public int getCurrentCredits() {
        return registrations.stream()
                .filter(r -> r.getStatus() == Registration.Status.CONFIRMED)
                .mapToInt(r -> r.getCourse().getCreditHours())
                .sum();
    }

    public List<Course> getRegisteredCourses() {
        List<Course> courses = new ArrayList<>();
        for (Registration r : registrations) {
            if (r.getStatus() == Registration.Status.CONFIRMED) {
                courses.add(r.getCourse());
            }
        }
        return courses;
    }

    @Override
    public String toString() {
        return studentId + " - " + name;
    }
}
