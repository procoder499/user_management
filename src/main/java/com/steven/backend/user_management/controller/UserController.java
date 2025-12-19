package com.steven.backend.user_management.controller;


import com.steven.backend.user_management.common.ApiResponse;
import com.steven.backend.user_management.dto.UserRequest;
import com.steven.backend.user_management.dto.UserResponse;
import com.steven.backend.user_management.entity.User;
import com.steven.backend.user_management.service.UserService;
import jakarta.validation.Valid;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService){
        this.userService = userService;
    }

    //GET /api/users
    @GetMapping
    public ResponseEntity<ApiResponse<List<UserResponse>>> getAllUsers() {
        return ResponseEntity.ok(
                ApiResponse.success("Get users successfully", userService.getAllUsers())
        );
    }

    //GET /api/users/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> getUserById(@PathVariable Long id){
        return ResponseEntity.ok(
                ApiResponse.success("Get user successfully", userService.getUserById(id))
        );
    }

    //POST /api/users
    @PostMapping
    public ResponseEntity<ApiResponse<UserResponse>> createUser(@Valid @RequestBody UserRequest request){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ApiResponse.success("Create user successfully", userService.createUser(request)));
    }

    //PUT /api/user/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<UserResponse>> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserRequest request) {
        return ResponseEntity.ok(
                ApiResponse.success("Update user successfully", userService.updateUser(id, request))
        );

    }

    // DELETE /api/users/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
        return ResponseEntity.ok(
                ApiResponse.success("Delete user successfully", null)
        );
    }
}
