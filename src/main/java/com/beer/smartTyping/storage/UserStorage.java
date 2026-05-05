package com.beer.smartTyping.storage;

import com.beer.smartTyping.model.User;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class UserStorage {
    private static final  String FILE_PATH = "users.txt";

    public void saveUser(User user){
        try(BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH,true))){
            String line = user.getId()+","
                    +user.getName()+","
                    +user.getEmail()+","
                    +user.getPassword()+","
                    +user.getStreak()+","
                    +user.getCreatedAt();
            writer.write(line);
            writer.newLine();
        }catch (IOException e){
            System.out.println("Error saving user "+e.getMessage());
        }
    }

    // Load all users from file
    public List<User> loadAllUsers(){
        List<User> users = new ArrayList<>();
        File file = new File(FILE_PATH);

        if (!file.exists()) return users;

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_PATH))){
            String line;

            while ((line = reader.readLine()) != null){
                if (line.trim().isEmpty()) continue;;
                String[] parts = line.split(",");
                if (parts.length <6) continue;; // skip malformed lines

                int id = Integer.parseInt(parts[0].trim());
                String name = parts[1].trim();
                String email = parts[2].trim();
                String password = parts[3].trim();
                int streak = Integer.parseInt(parts[4].trim());
                String createdAt = parts[5].trim();

                users.add(new User(id,name,email,password,streak,createdAt));

            }

        }catch (IOException e){
            System.out.println("Error loading users: "+e.getMessage());
        }
        return users;
    }

    public void saveAllUsers(List<User> users){
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_PATH,false))){
            for (User user: users){
                String line = user.getId()+","
                        +user.getName()+","
                        +user.getEmail()+","
                        +user.getPassword()+","
                        +user.getStreak()+","
                        +user.getCreatedAt();
                writer.write(line);
                writer.newLine();
            }
        }catch (IOException e){
            System.out.println("Error saving users: "+e.getMessage());
        }
    }

}
