package com.spas.crss.model;

public class CoD {
    private String codId;
    private String name;
    private String email;
    private String password;
    private String department;

    public CoD(String codId, String name, String email, String password, String department) {
        this.codId = codId;
        this.name = name;
        this.email = email;
        this.password = password;
        this.department = department;
    }

    public String getCodId() { return codId; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getDepartment() { return department; }

    public void setPassword(String password) { this.password = password; }

    @Override
    public String toString() {
        return codId + " - " + name + " (CoD, " + department + ")";
    }
}
