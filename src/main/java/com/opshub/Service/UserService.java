package com.opshub.Service;
import org.springframework.stereotype.*;
import com.opshub.Repository.UserRepository;
import com.opshub.Entity.User;
import java.util.*;
@Service
public class UserService {
    private final UserRepository userRepository;
    public UserService(UserRepository userRepository){
        this.userRepository=userRepository;
    }
    public User registerUser(User user){
        if(userRepository.existsByEmail(user.getEmail())){
            throw new RuntimeException("Email already registered");
        }
        user.setRole();
        return userRepository.save(user);
    }
    public User getUserByEmail(String email){
        Optional<User> optuser=userRepository.findByEmail(email);
        if(!optuser.isEmpty()){
            User user=optuser.get();
            return user;
        }
        throw new RuntimeException("User not found");
    }
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }
    /*public void deleteUserById(Long id){
        Optional<User> optuser = userRepository.findById(id);
        if(optuser.isPresent()){
            userRepository.deleteById(id);
        }else {
            throw new RuntimeException("User not found");
        }
    }*/
    public void deleteUserById(Long id){
        if(userRepository.existsById(id)){
            userRepository.deleteById(id);
        }else{
            throw new RuntimeException("User not found ");
        }
    }
    public User updateUserDepartment(Long id, String department){
        if(userRepository.existsById(id)){
            Optional<User> optuser = userRepository.findById(id);
            User user = optuser.get();
            user.setDepartment(department);
            userRepository.save(user);
            return user;
        }else{
            throw new RuntimeException("User not found");
        }
    }
}

