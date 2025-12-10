package com.reward_project.music.entity;

import java.util.Date;

public class UserToken {
    private int id;
    private String name;
    private String password;
    private int age;
    private int gender;
    private String email;
    private String interest;
    private Date loginTime;
    private String status;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public int getGender() {
        return gender;
    }

    public void setGender(int gender) {
        this.gender = gender;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getInterest() {
        return interest;
    }

    public void setInterest(String interest) {
        this.interest = interest;
    }

    public Date getLoginTime() {
        return loginTime;
    }

    public void setLoginTime(Date createTime) {
        this.loginTime = createTime;
    }


    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public UserToken(int id, String name, String password, int age, int gender, String email, String interest, Date loginTime, String status) {
        this.id = id;
        this.name = name;
        this.password = password;
        this.age = age;
        this.gender = gender;
        this.email = email;
        this.interest = interest;
        this.loginTime = loginTime;
        this.status = status;
    }

    public UserToken() {
    }

    @Override
    public String toString() {
        return "UserToken{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", password='" + password + '\'' +
                ", age=" + age +
                ", gender=" + gender +
                ", email='" + email + '\'' +
                ", interest='" + interest + '\'' +
                ", loginTime=" + loginTime +
                ", status='" + status + '\'' +
                '}';
    }
}
