package com.example.usersmanagementsoftware.Controller;

import com.example.usersmanagementsoftware.Api.ApiResponse;
import com.example.usersmanagementsoftware.Model.Users;
import com.example.usersmanagementsoftware.Repository.UsersRepository;
import com.example.usersmanagementsoftware.Service.UsersService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/user")
@RequiredArgsConstructor
public class UsersController {

    private final UsersService usersService;

    @GetMapping("/get-all-users")
    public ResponseEntity<?> findAllUsers() {
        return ResponseEntity.status(200).body(usersService.findAll());
    }

    @PostMapping("/add-user")
    public ResponseEntity<?> addUser(@Valid @RequestBody Users user, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        usersService.addUser(user);
        return ResponseEntity.status(200).body(new ApiResponse("User added successfully"));
    }

    @PutMapping("/update-user/{id}")
    public ResponseEntity<?> updateUser(@Valid @RequestBody Users user, Errors errors, @PathVariable Integer id) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        usersService.updateUser(user, id);
        return ResponseEntity.status(200).body(new ApiResponse("User updated successfully"));
    }

    @DeleteMapping("/delete-user/{id}")
    public ResponseEntity<?> deleteUser(@PathVariable Integer id) {
        usersService.deleteUser(id);
        return ResponseEntity.status(200).body(new ApiResponse("User deleted successfully"));
    }

    @PostMapping("/check")
    public ResponseEntity<?> checkUsernameAndPassword(@RequestParam String username, @RequestParam String password) {
        usersService.checkUsernameAndPassword(username, password);
        return ResponseEntity.status(200).body(new ApiResponse("Username and password check successfully"));
    }

    @GetMapping("/by-email")
    public ResponseEntity<?> getByEmail(@RequestParam String email) {
        return ResponseEntity.ok(usersService.getByEmail(email));
    }

    @GetMapping("/by-role")
    public ResponseEntity<?> getAllByRole(@RequestParam String role) {
        return ResponseEntity.ok(usersService.getAllByRole(role));
    }

    @GetMapping("/by-age")
    public ResponseEntity<?> getAllByAgeGte(@RequestParam Integer minAge) {
        return ResponseEntity.ok(usersService.getAllByAgeGte(minAge));
    }
}
