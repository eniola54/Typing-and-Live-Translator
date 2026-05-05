package com.beer.smartTyping.service;

import com.beer.smartTyping.model.User;
import com.beer.smartTyping.storage.UserStorage;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class AuthService {
    private ArrayList<User> users;
    private HashMap<Integer,User> idMap; // Id - user (for ID lookUP)
    private HashMap<String,User> emailMap; // email - user for (login lookUP)
    private User userTest;
    private UserStorage storage;

    public AuthService(){
        this.users = new ArrayList<>();
        this.idMap = new HashMap<>();
        this.storage = new UserStorage();
        this.emailMap = new HashMap<>();

        loadFromFile();

    }

    public User signUp (String name,String email,String password){
        if (name == null || name.trim().isEmpty()){
            System.out.println("Error: Name cannot be empty.");
            return null;
        }
        if (email == null || email.trim().isEmpty()){
            System.out.println("Error: Email cannot be empty");
            return null;
        }
        if (password == null || password.trim().isEmpty()){
            System.out.println("Error: Password cannot be empty.");
            return null;
        }
        //check if email already exits
        if (emailMap.containsKey(email.toLowerCase())){
            System.out.println("Error: An account with that email already exists.");
            return null;
        }

        int id = users.size() +1;
        String createdAt = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm"));

        User newUser = new User(id,name.trim(),email.toLowerCase().trim(),password,0,createdAt);

        addToMemory(newUser);
        storage.saveUser(newUser);

        System.out.println("Account created successfully! Welcome, "+name+".");
        return newUser;
    }


    public User login(String email,String password){
        if (email == null || email.trim().isEmpty()){
            System.out.println("Error: Email cannot be empty.");
            return null;
        }
        if (password == null || password.trim().isEmpty()){
            System.out.println("Error: Password cannot be empty.");
            return null;
        }

        User user = emailMap.get(email.toLowerCase().trim());

        if (user == null){
            System.out.println("Error: No account found with that email.");
            return null;
        }

        if (!user.getPassword().equals(password)){
            System.out.println("Error: Incorrect password.");
            return null;
        }

        System.out.println("Login successful! Welcome back, "+user.getName()+".");
        return user;
    }

    private void loadFromFile(){
        List<User> savedUsers = storage.loadAllUsers();
        for (User user : savedUsers){
            addToMemory(user);
        }
        System.out.println(savedUsers.size() +" user(s) load from storage.");
    }

    private void addToMemory(User user){
        users.add(user);
        emailMap.put(user.getEmail().toLowerCase(),user);
        idMap.put(user.getId(),user);
    }

    public User getUserById(int id){
        return idMap.get(id);
    }

    public List<User> getAllUsers(){
        return users;
    }

}
