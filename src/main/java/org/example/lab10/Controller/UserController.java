package org.example.lab10.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.lab10.ApiResponse.ApiResponse;
import org.example.lab10.Model.User;
import org.example.lab10.Service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @GetMapping("/get")
    public ResponseEntity<?>getAllUsers(){
        return ResponseEntity.ok(userService.getAllUsers());
    }

    @PostMapping("/post")
    public ResponseEntity<?> addUser(@RequestBody @Valid User user, Errors errors){

        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        userService.addUser(user);
        return ResponseEntity.ok(new ApiResponse("USER CONTROLLER(user added successfully)"));
    }


    @PutMapping("/put/{id}")
    public ResponseEntity<?> updateUser(@PathVariable Integer id, @Valid @RequestBody User user, Errors errors){

        if (errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }

        Boolean isUpdated = userService.updateUser(id, user);

        if (!isUpdated){
            return ResponseEntity.status(404).body(new ApiResponse("USER CONTROLLER(user not found)"));
        }
        return ResponseEntity.status(200).body(new ApiResponse("USER CONTROLLER(user updated successfully)"));
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id){
        Boolean isDeleted = userService.deleteUser(id);

        if (!isDeleted){
            return ResponseEntity.status(400).body(new ApiResponse("USER CONTROLLER(user not found)"));
        }

        return ResponseEntity.ok(new ApiResponse("USER CONTROLLER(user deleted successfully)"));
    }

}
