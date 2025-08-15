package com.student.crud.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "students") // optional, but better for naming
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // ✅ Better for MySQL
    @Column(name = "id")
    private long id;

    @Column(name = "name", nullable = false)
    private String name;

    @Column(name = "student_group") // ✅ Avoid SQL keyword 'group'
    private String studentGroup;

    @Column(name = "course")
    private String course;

    @Column(name = "age")
    private int age;

    // ✅ No-argument constructor (needed by JPA)
    public Student() {
    }

    // ✅ Constructor without ID for creating new students
    public Student(String name, String studentGroup, String course, int age) {
        this.name = name;
        this.studentGroup = studentGroup;
        this.course = course;
        this.age = age;
    }

    // ✅ Getters and Setters
    public long getId() {
        return id;
    }
    public void setId(long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getStudentGroup() {
        return studentGroup;
    }
    public void setStudentGroup(String studentGroup) {
        this.studentGroup = studentGroup;
    }

    public String getCourse() {
        return course;
    }
    public void setCourse(String course) {
        this.course = course;
    }

    public int getAge() {
        return age;
    }
    public void setAge(int age) {
        this.age = age;
    }
}
