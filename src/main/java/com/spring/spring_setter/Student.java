package com.spring.spring_setter;

public class Student {
    // CHANGE THIS FROM int TO long
    private long studentId; 
    private String studentName;
    private String studentAddress;

    // CHANGE GETTER TO RETURN long
    public long getStudentId() {
        return studentId;
    }

    // CHANGE SETTER TO ACCEPT long
    public void setStudentId(long studentId) {
        System.out.println("Setting Student ID...");
        this.studentId = studentId;
    }

    public String getStudentName() {
        return studentName;
    }
    public void setStudentName(String studentName) {
        System.out.println("Setting Student Name...");
        this.studentName = studentName;
    }

    public String getStudentAddress() {
        return studentAddress;
    }
    public void setStudentAddress(String studentAddress) {
        System.out.println("Setting Student Address...");
        this.studentAddress = studentAddress;
    }

    public Student() {
        super();
    }

    @Override
    public String toString() {
        return "Student [Id=" + studentId + ", Name=" + studentName + ", Address=" + studentAddress + "]";
    }
}