package com.zomato.zomatoDemo.service;

import com.zomato.zomatoDemo.domain.User;
import com.zomato.zomatoDemo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;


    public String saveUser(User user) {
        user.setUserId(UUID.randomUUID().toString());
        user.setCreatedBy("ADMIN");
        user.setCreatedTime(LocalDateTime.now());
        userRepository.save(user);
        return "Registration Done Congratulation..!";
    }

    public User fetchUser(Long user) {
        return userRepository.findById(user).get();
    }

    public List<User> fetchUser() {
        return userRepository.findAll();
    }

    public String findUser(String userName, String passWord) {
        String result = null;
        User byUserNameAndUserPassword = userRepository.findByUserNameAndUserPassword(userName, passWord);
        if (byUserNameAndUserPassword != null) {
            result = "success";
        } else {
            result = "fails";

        }
        return result;
    }


}
