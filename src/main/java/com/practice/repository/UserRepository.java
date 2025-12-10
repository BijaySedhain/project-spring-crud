package com.practice.repository;

import com.practice.db.DatabaseConnection;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserRepository {

    private DatabaseConnection db;

    public UserRepository(DatabaseConnection db) {
        this.db = db;
    }

    public void save(String user){
        db.addUsers(user);
    }

    public List<String> findALl(){
        return db.getUsers();
    }
}
