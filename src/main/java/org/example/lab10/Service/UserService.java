package org.example.lab10.Service;


import lombok.RequiredArgsConstructor;
import org.example.lab10.Model.User;
import org.example.lab10.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {
    
    
    private final UserRepository userRepository;
    
    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User getSingleUser(Integer id){
        return userRepository.getById(id);
    }


    public void addUser(User user){
        userRepository.save(user);
    }


    public Boolean updateUser(Integer id, User user){
        User oldUser = userRepository.getById(id);

        if (oldUser == null){
            return false;
        }

        oldUser.setName(user.getName());
        oldUser.setMail(user.getMail());
        oldUser.setPassword(user.getPassword());
        oldUser.setAge(user.getAge());
        oldUser.setRole(user.getRole());
        userRepository.save(oldUser);
        return true;
    }

    public Boolean deleteUser(Integer id){
        User user = userRepository.getById(id);
        if (user == null){
            return false;
        }

        userRepository.delete(user);
        return true;
    }
}
