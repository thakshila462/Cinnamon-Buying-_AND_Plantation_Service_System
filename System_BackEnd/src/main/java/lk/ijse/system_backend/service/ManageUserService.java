package lk.ijse.system_backend.service;

import lk.ijse.system_backend.Repository.UserRepository;
import lk.ijse.system_backend.dto.RegisterDto;
import lk.ijse.system_backend.entity.Role;
import lk.ijse.system_backend.entity.User;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.http.HttpStatus;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ManageUserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    // ===============================
    // GET ALL USERS
    // ===============================
    public List<RegisterDto> getAllUsers() {

        return userRepository.findAll()
                .stream()
                .map(user -> new RegisterDto(
                        user.getId(),
                        user.getUsername(),
                        null,
                        user.getRole()
                ))
                .collect(Collectors.toList());
    }

    // ===============================
    // ADD USER
    // ===============================
    public RegisterDto addUser(RegisterDto dto) {

        if (userRepository.findByUsername(dto.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }

        Role role;

        try {
            role = dto.getRole() != null ? Role.valueOf(dto.getRole()) : Role.USER;
        } catch (IllegalArgumentException e) {
            role = Role.USER;
        }

        User user = User.builder()
                .username(dto.getUsername())
                .password(passwordEncoder.encode(dto.getPassword()))
                .role(role)
                .build();

        userRepository.save(user);

        return new RegisterDto(
                user.getId(),
                user.getUsername(),
                null,
                user.getRole()
        );
    }

    // ===============================
    // UPDATE ROLE
    // ===============================
    public RegisterDto updateRole(Long id, String roleStr) {

        User user = userRepository.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));

        Role role;

        try {
            role = Role.valueOf(roleStr);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Invalid role: " + roleStr);
        }

        user.setRole(role);
        userRepository.save(user);

        return new RegisterDto(
                user.getId(),
                user.getUsername(),
                null,
                user.getRole()
        );
    }

    // ===============================
    // DELETE USER
    // ===============================
    public void deleteUser(Long id) {

        if (!userRepository.existsById(id)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found");
        }

        userRepository.deleteById(id);
    }
}