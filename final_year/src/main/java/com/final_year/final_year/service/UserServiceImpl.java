package com.final_year.final_year.service;

import com.final_year.final_year.entity.User;
import com.final_year.final_year.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    @Autowired
    private UserRepository userRepository;

    @Override
    public User createUser(User user) {
        try {
            User u = new User();
            u.setEmail(user.getEmail());
            u.setName(user.getName());
            User savedUser = userRepository.save(u);
            return savedUser;
        } catch (Exception e) {
            System.out.println(e);
            return null;
        }

    }

    @Override
    public User readUser(long id) {
        try {
            User u = userRepository.findById(id).orElse(null);
            if(u==null) {
                return null;
            }
            return u=userRepository.findById(id).get();
        } catch (Exception e) {
            System.out.println(e);
            return null;
         }
        }

    @Override
    public String updateUser(long id, User user) {
        try {
            if (userRepository.existsById(id)) {
                User u = userRepository.findById(id).get();
                if (user.getName() != null) {
                    u.setName(user.getName());
                }
                if (user.getEmail() != null) {
                    u.setEmail(user.getEmail());
                }
                userRepository.save(u);

                return "Updated for saving: " + user;
            }
        } catch (Exception e) {
            System.out.println(e);

        }
        return "Not Updated for saving: " + user;
    }

    @Override
    public boolean deleteUser(long id) {
        boolean deleted=false;
        User user = userRepository.findById(id).orElse(null);
        if (user != null) {
            userRepository.deleteById(id);
            deleted =true;
        } else {
            deleted=false;
        }
        return deleted;
    }

    @Override
    public List<User> readAllUser() {
        List<User> users = userRepository.findAll();
        List<User> users1 = new ArrayList<>();
        for(User user : users){
            User u1=new User();
            u1.setId(user.getId());
            u1.setEmail(user.getEmail());
            u1.setName(user.getName());
            users1.add(u1);
        }
        return users1;
    }
}
