package com.studyroom.backend.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

import com.studyroom.backend.util.Background;
import com.studyroom.backend.util.Role;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    // =========================
    // Basic Information
    // =========================

    private String name;

    @Column(unique = true, nullable = false)
    private String username;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(unique = true)
    private String mobile;

    // =========================
    // Authentication
    // =========================

    private String password;

    @Enumerated(EnumType.STRING)
    private Role role = Role.USER;

    @Column(nullable = false)
    private String provider = "LOCAL";

    // =========================
    // Academic Background
    // =========================

    @Enumerated(EnumType.STRING)
    private Background background;

    private String educationLevel;

    private String course;

    private String specialization;

    private String collegeOrInstitute;

    private Integer yearOfStudy;

    // =========================
    // Study Goal
    // =========================

    private String goal;

    private String exam;

    private Integer targetYear;

    // =========================
    // Study Preferences
    // =========================

    private String studyPreference;

    // =========================
    // Account Information
    // =========================

    private LocalDateTime createdAt = LocalDateTime.now();

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public String getProvider() {
        return provider;
    }

    public void setProvider(String provider) {
        this.provider = provider;
    }

    public Background getBackground() {
        return background;
    }

    public void setBackground(Background background) {
        this.background = background;
    }

    public String getEducationLevel() {
        return educationLevel;
    }

    public void setEducationLevel(String educationLevel) {
        this.educationLevel = educationLevel;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getCollegeOrInstitute() {
        return collegeOrInstitute;
    }

    public void setCollegeOrInstitute(String collegeOrInstitute) {
        this.collegeOrInstitute = collegeOrInstitute;
    }

    public Integer getYearOfStudy() {
        return yearOfStudy;
    }

    public void setYearOfStudy(Integer yearOfStudy) {
        this.yearOfStudy = yearOfStudy;
    }

    public String getGoal() {
        return goal;
    }

    public void setGoal(String goal) {
        this.goal = goal;
    }

    public String getExam() {
        return exam;
    }

    public void setExam(String exam) {
        this.exam = exam;
    }

    public Integer getTargetYear() {
        return targetYear;
    }

    public void setTargetYear(Integer targetYear) {
        this.targetYear = targetYear;
    }

    public String getStudyPreference() {
        return studyPreference;
    }

    public void setStudyPreference(String studyPreference) {
        this.studyPreference = studyPreference;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "User [id=" + id
                + ", name=" + name
                + ", username=" + username
                + ", email=" + email
                + ", mobile=" + mobile
                + ", role=" + role
                + ", provider=" + provider
                + ", background=" + background
                + ", educationLevel=" + educationLevel
                + ", course=" + course
                + ", specialization=" + specialization
                + ", collegeOrInstitute=" + collegeOrInstitute
                + ", yearOfStudy=" + yearOfStudy
                + ", goal=" + goal
                + ", exam=" + exam
                + ", targetYear=" + targetYear
                + ", studyPreference=" + studyPreference
                + ", createdAt=" + createdAt
                + "]";
    }
}