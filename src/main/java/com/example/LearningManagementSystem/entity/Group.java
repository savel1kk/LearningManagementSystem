package com.example.LearningManagementSystem.entity;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "groups")
public class Group {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @ManyToMany
    @JoinTable(name = "student_groups", joinColumns = @JoinColumn(name = "group_id"), inverseJoinColumns = @JoinColumn(name = "student_id"))
    @Setter(AccessLevel.NONE)
    private List<Student> students = new ArrayList<>();

    @ManyToMany(mappedBy = "groups")
    @Setter(AccessLevel.NONE)
    private List<Course>courses = new ArrayList<>();

    public Group(String name) {
        this.name = name;
    }

    public void addStudent(Student student) {
        if (!students.contains(student)){
            students.add(student);
            student.getGroups().add(this);
        }
    }

    public void removeStudent(Student student) {
        if (students.remove(student)) {
            student.getGroups().remove(this);
        }
    }
}
