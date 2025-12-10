package com.reward_project.music.controller.cmd;

public class UserRegisterCmd {
    private String name;
    private String password;
    private int age;
    private int gender;
    private String email;
    private String interest;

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

    public UserRegisterCmd(String password, String name, int age, String email, String interest, int gender) {
        this.password = password;
        this.name = name;
        this.age = age;
        this.email = email;
        this.interest = interest;
        this.gender = gender;
    }

    public UserRegisterCmd() {
    }
}
