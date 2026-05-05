package com.beer.smartTyping.model;

public class User {
    private int id;
    private String name;
    private String email;
    private String password;
    private int streak;
    private String createdAt;

    public User(int id,String name,String email,String password,int streak,String createdAt){
        this.id = id;
        this.name = name;
        this.email =email;
        this.password = password;
        this.streak = streak;
        this.createdAt = createdAt;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getEmail() {
        return email;
    }

    public String getPassword() {
        return password;
    }

    public int getStreak() {
        return streak;
    }
    public String getCreatedAt(){return createdAt;}

    public void setStreak(int streak){
        this.streak = streak;
    }
    public void setPassword(String password){
        this.password = password;
    }

    @Override
    public String toString() {
        return "User{id=" + id + ", name=" + name + ", email=" + email + ", streak=" + streak + ", createdAt=" + createdAt + "}";
    }
}
