package org.example.usersmanagmentsystem.Service;

import lombok.RequiredArgsConstructor;
import org.example.usersmanagmentsystem.Api.ApiException;
import org.example.usersmanagmentsystem.Model.User;
import org.example.usersmanagmentsystem.Repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public List<User> getUsers() {
        List<User> users = userRepository.findAll();

        if(users.isEmpty()){
            throw new ApiException("No users were found!");
        }

        return users;
    }


    public void addUser(User user){
        userRepository.save(user);
    }


    public void updateUser(Integer id, User user){
        User oldUser = userRepository.findUserById(id);

        if(oldUser == null){
            throw new ApiException("User was not found!");
        }

        oldUser.setName(user.getName());
        oldUser.setUsername(user.getUsername());
        oldUser.setPassword(user.getPassword());
        oldUser.setEmail(user.getEmail());
        oldUser.setRole(user.getRole());
        oldUser.setAge(user.getAge());

        userRepository.save(oldUser);

    }

    public void deleteUser(Integer id){
        User user = userRepository.findUserById(id);

        if(user == null){
            throw new ApiException("User was not found!");
        }

        userRepository.delete(user);
    }


    public void checkUsernameAndPassword(String username, String password){
        User user = userRepository.findUserByUsernameAndPassword(username, password);

        if(user == null){
            throw new ApiException("Invalid username or password");
        }

    }

    public User getUserByEmail(String email){
        User user = userRepository.findUserByEmail(email);

        if(user == null){
            throw new ApiException("User was not found!");
        }

        return user;
    }

    public List<User> getUsersWithRole(String role){
        List<User> userList = userRepository.findUsersByRole(role);

        if(userList.isEmpty()){
            throw new ApiException("No users with that role were found!");
        }

        return userList;
    }

    public List<User> getUsersByAge(Integer age){
        List<User> userList = userRepository.findUsersByAge(age);

        if(userList.isEmpty()){
            throw new ApiException("No users with the specified age were found!");
        }

        return userList;
    }
}
