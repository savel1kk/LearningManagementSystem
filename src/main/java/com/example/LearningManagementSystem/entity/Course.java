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
@Table(name = "courses")
public class Course {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length = 2000)
    private String name;

    @Column(length = 2000)
    private String description;

    @ManyToMany
    @JoinTable(name = "course_group", joinColumns = @JoinColumn(name = "course_id"), inverseJoinColumns = @JoinColumn(name = "group_id"))
    @Setter(AccessLevel.NONE)
    private List<Group> groups = new ArrayList<>();

    @ManyToOne(optional = false)
    @JoinColumn(name = "teacher_id", nullable = false)
    private Teacher teacher;

    public Course(String name, String description) {
        this.name = name;
        this.description = description;
    }

    public void addGroup(Group group) {
        if(!groups.contains(group)) {
            groups.add(group);
            group.getCourses().add(this);
        }
    }

    public void removeGroup (Group group) {
        if (groups.remove(group)) {
            group.getCourses().remove(this);
        }
    }
}
