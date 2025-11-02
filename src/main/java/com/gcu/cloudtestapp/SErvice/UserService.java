package com.gcu.cloudtestapp.SErvice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;  
import com.gcu.cloudtestapp.repository.UserRepository;
import com.gcu.cloudtestapp.model.User;





@Service
public class UserService 
{
    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers()
    {
        return userRepository.findAll();
    }

    public User getUserById(Long id)
    {
        return userRepository.findById(id).orElse(null);
    }

    public void deleteUser(Long id)
    {
        userRepository.deleteById(id);
    }

    public User saveUser(User user)
    {
        return userRepository.save(user);
    }

}
