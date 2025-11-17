package com.udacity.jwdnd.course1.cloudstorage.services;

import com.udacity.jwdnd.course1.cloudstorage.Mapper.UserMapper;
import com.udacity.jwdnd.course1.cloudstorage.model.User;
import org.springframework.stereotype.Service;

import java.security.SecureRandom;
import java.util.Base64;

@Service
public class UserService {

    private final UserMapper userMapper;
    private final HashService hashService;

    public UserService(UserMapper userMapper, HashService hashService) {
        this.userMapper = userMapper;
        this.hashService = hashService;
    }

    
    public int createUser(User user) {
        
        SecureRandom random = new SecureRandom();
        byte[] salt = new byte[16];
        random.nextBytes(salt);
        String encodedSalt = Base64.getEncoder().encodeToString(salt);

        
        String hashedPassword = hashService.getHashedValue(user.getPassword(), encodedSalt);

       
        User newUser = new User(
                null,
                user.getUsername(),
                encodedSalt,
                hashedPassword,
                user.getFirstname(),
                user.getLastname()
        );

        return userMapper.insert(newUser);
    }

    public User getUser(String username) {
        return userMapper.getUserByUsername(username);
    }

    
    public User getUserById(Integer userid) {
        return userMapper.getUserById(userid);
    }

    
    public boolean isUsernameAvailable(String username) {
        return getUser(username) == null;
    }

    public Integer getUserId(String username) {
        User user = getUser(username);
        return user != null ? user.getUserid() : null;
    }
}
