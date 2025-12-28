package tech.hariprasath.authservice.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import tech.hariprasath.authservice.dto.CompleteProfileRequest;
import tech.hariprasath.authservice.dto.UserRequest;
import tech.hariprasath.authservice.dto.UserResponse;
import tech.hariprasath.authservice.resolver.annotation.UserId;
import tech.hariprasath.authservice.service.JwtService;
import tech.hariprasath.authservice.service.UserService;

import java.util.Map;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;
    private final JwtService jwtService;

    @PostMapping("/register")
    public ResponseEntity<Map<String, ?>> registerUser(@RequestBody @Validated UserRequest userRequest) {
        UserResponse newUser = userService.registerUser(userRequest);
        final String token = jwtService.generateToken(newUser.email());
        return ResponseEntity.status(HttpStatus.CREATED).body(Map.of("user", newUser ,"token", token));
    }

    @PostMapping("/complete-profile")
    public ResponseEntity<UserResponse> updateUser(@UserId String email, @RequestBody @Validated CompleteProfileRequest userRequest) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.completeProfile(email, userRequest));
    }

    @GetMapping("/my-profile")
    public ResponseEntity<UserResponse> getMyDetails(@UserId String email) {
        return ResponseEntity.status(HttpStatus.OK).body(userService.getUser(email));
    }
}
