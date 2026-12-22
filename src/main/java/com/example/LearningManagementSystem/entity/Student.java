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
@Table(name = "students")
public class Student {


    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;

    @ManyToMany(mappedBy = "students")
    @Setter(AccessLevel.NONE)
    private List<Group> groups = new ArrayList<>();

    public Student(String lastName, String firstName) {
        this.lastName = lastName;
        this.firstName = firstName;
    }

    public void addGroup(Group group) {
        if (!groups.contains(group)) {
            groups.add(group);
            group.getStudents().add(this);
        }
    }

    public void removeGroup(Group group) {
        if (groups.remove(group)) {
            group.getStudents().remove(this);
        }
    }
}
