package com.project.userTest.User;

import com.project.userTest.User.dto.UserRequest;
import com.project.userTest.User.dto.UserResponse;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/users")  // ← MUDEI PARA /users (sem v1/)
@AllArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest request) {
        var user = userService.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(user);
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getUserById(@PathVariable String id) {
        UserResponse user = userService.getUserById(UUID.fromString(id));
        return ResponseEntity.ok(user);
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUsers() {
        List<UserResponse> listUsers = userService.getAllUsers();
        return ResponseEntity.ok(listUsers);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteById(@PathVariable String id) {
        userService.deleteById(UUID.fromString(id));
        return ResponseEntity.noContent().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable String id, @RequestBody UserRequest request) {
        UserResponse updatedUser = userService.updateUserById(UUID.fromString(id), request);
        return ResponseEntity.ok(updatedUser); // ← Aqui está o que faltava!
    }

    ////@PostMapping("musics/{id}")
    //public ResponseEntity<UserResponse> addFavoriteMusic(@PathVariable String id)
}