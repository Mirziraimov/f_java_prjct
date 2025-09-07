package com.example.demo.Models;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
@Table (name = "userss")
public class Userss {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long ID;
    private String name;
    private String email;

    @Override
    public String toString() {
        return "UserssRepo{" +
                "ID=" + ID +
                ", name='" + name + '\'' +
                ", email='" + email + '\'' +
                ", birthday=" + birthday +
                ", age=" + age +
                '}';
    }

    private LocalDate birthday;
    private Integer age;

    public Userss(Long ID, String name, String email, LocalDate birthday, Integer age) {
        this.ID = ID;
        this.name = name;
        this.email = email;
        this.birthday = birthday;
        this.age = age;
    }

    public Userss(){}

    public void setID(Long ID) {
        this.ID = ID;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setBirthday(LocalDate birthday) {
        this.birthday = birthday;
    }

    public void setAge(Integer age) {
        this.age = age;
    }

    public Long getID() {
        return ID;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public LocalDate getBirthday() {
        return birthday;
    }

    public Integer getAge() {
        return age;
    }

}
