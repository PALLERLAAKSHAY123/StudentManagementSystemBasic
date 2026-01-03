package com.example.studentManage.models;
import jakarta.persistence.*;


@Entity
@Table(name = "students")

public class Student {
    @Id

    private String name;
    private Long id;
    private double marks;
    private String course;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getMarks() {
        return marks;
    }

    public void setMarks(double marks) {
        this.marks = marks;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public Student() {
    }
    public Student(Long id, String name, String email, String course) {
        this.id = id;
        this.name = name;
        this.marks = marks;
        this.course = course;
    }


}
