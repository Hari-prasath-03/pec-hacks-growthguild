package tech.hariprasath.authservice.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import tech.hariprasath.authservice.dto.CompleteProfileRequest;
import tech.hariprasath.authservice.dto.UserRequest;
import tech.hariprasath.authservice.dto.UserResponse;
import tech.hariprasath.authservice.exception.UserAlreadyExist;
import tech.hariprasath.authservice.model.UserEntity;
import tech.hariprasath.authservice.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserResponse registerUser(UserRequest userRequest) {
        if (userRepository.existsByEmail(userRequest.email())) {
            throw new UserAlreadyExist("Email Already Exists");
        }
        UserEntity newUser = UserEntity.builder()
                .name(userRequest.name())
                .email(userRequest.email())
                .password(passwordEncoder.encode(userRequest.password()))
                .build();
        return toUserResponse(userRepository.save(newUser));
    }

    private UserResponse toUserResponse(UserEntity user) {
        return UserResponse.builder()
                .id(user.getId().toString())
                .name(user.getName())
                .email(user.getEmail())
                .address(user.getAddress())
                .phoneNumber(user.getPhoneNumber())
                .artisanSpecialization(user.getArtisanSpecialization())
                .createdAt(user.getCreatedAt().toString())
                .build();
    }

    public UserResponse completeProfile(String email, CompleteProfileRequest userRequest) {
        UserEntity existingUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User with " + email + " not found"));

        existingUser.setAddress(userRequest.address());
        existingUser.setPhoneNumber(userRequest.phoneNumber());
        existingUser.setArtisanSpecialization(userRequest.address());
        userRepository.save(existingUser);
        return toUserResponse(existingUser);
    }

    public UserResponse getUser(String email) {
        UserEntity existingUser = userRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User with " + email + " not found"));
        return toUserResponse(existingUser);
    }
}
