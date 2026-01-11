package com.RESTAPI.restAPI;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.LocalDate;
import java.util.ArrayList;

@Component
public class UserDAO {

    public static ArrayList<User> users = new ArrayList<>();

    public static long userCount=0;

    static {
        users.add(new User(++userCount,"avin", LocalDate.now().minusYears(21)));
        users.add(new User(++userCount,"athul", LocalDate.now().minusYears(23)));
        users.add(new User(++userCount,"krishnadev", LocalDate.now().minusYears(22)));
    }

    public static ArrayList<User> getAllUsers() {
        return users;
    }

    public static User getUserById(Long id){
        for(User user: users){
            if(user.getId() == id) return user;
        }
        return null;
    }

    public static User setUser(User user){
        user.setId(++userCount);
        users.add(user);
        return user;
    }
}
