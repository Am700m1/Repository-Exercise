package org.example.usersmanagmentsystem.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.usersmanagmentsystem.Api.ApiResponse;
import org.example.usersmanagmentsystem.Model.User;
import org.example.usersmanagmentsystem.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @GetMapping("/get")
    public ResponseEntity<?> getUsers(){
        return ResponseEntity.status(200).body(userService.getUsers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        userService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("User was added successfully"));

    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @RequestBody User user, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        userService.updateUser(id, user);
        return ResponseEntity.status(200).body(new ApiResponse("user was updated successfully"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        userService.deleteUser(id);
        return ResponseEntity.status(200).body(new ApiResponse("User was deleted successfully"));
    }

    @GetMapping("/check-username-and-password/{username}/{password}")
    public ResponseEntity<?> checkUsernameAndPassword(@PathVariable String username, @PathVariable String password){
        userService.checkUsernameAndPassword(username, password);
        return ResponseEntity.status(200).body(new ApiResponse("Username and password are correct"));
    }

    @GetMapping("/get-by-email/{email}")
    public ResponseEntity<?> getUserByEmail(@PathVariable String email){
        return ResponseEntity.status(200).body(userService.getUserByEmail(email));
    }

    @GetMapping("/get-by-role/{role}")
    public ResponseEntity<?> getUsersByRole(@PathVariable String role){
        return ResponseEntity.status(200).body(userService.getUsersWithRole(role));
    }

    @GetMapping("/get-by-age/{age}")
    public ResponseEntity<?> getUsersByAge(@PathVariable Integer age){
        return ResponseEntity.status(200).body(userService.getUsersByAge(age));
    }

}
