package com.oop;

import java.util.List;

public class Student {

    private String name;
    private String email;
    private String phone;
    private List<String> subjects;

    public Student(String name, String email, String phone, List<String> subjects) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.subjects = subjects;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public List<String> getSubjects() {
        return subjects;
    }

    public void setSubjects(List<String> subjects) {
        this.subjects = subjects;
    }

    @Override
    public String toString() {
        return "{" +
                "name:'" + name + '\'' +
                ", email:'" + email + '\'' +
                ", phone:'" + phone + '\'' +
                ", subjects:" + subjects +
                '}';
    }
}
