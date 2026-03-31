package lk.ijse.system_backend.service;

import lk.ijse.system_backend.Repository.UserRepository;
import lk.ijse.system_backend.dto.AuthDto;
import lk.ijse.system_backend.dto.AuthResponseDto;
import lk.ijse.system_backend.dto.RegisterDto;
import lk.ijse.system_backend.entity.Role;
import lk.ijse.system_backend.entity.User;
import lk.ijse.system_backend.util.JwtUtil;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtil jwtUtil;

    // PUBLIC USER SIGNUP
    public String saveUser(RegisterDto registerDTO) {
        if (userRepository.findByUsername(registerDTO.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }

        User user = User.builder()
                .username(registerDTO.getUsername())
                .password(passwordEncoder.encode(registerDTO.getPassword()))
                .role(Role.USER)
                .build();

        userRepository.save(user);
        return "User registered successfully";
    }

    // ADMIN CREATION
    public String createAdmin(RegisterDto registerDTO) {
        if (userRepository.findByUsername(registerDTO.getUsername()).isPresent()) {
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Username already exists");
        }

        User admin = User.builder()
                .username(registerDTO.getUsername())
                .password(passwordEncoder.encode(registerDTO.getPassword()))
                .role(Role.ADMIN)
                .build();

        userRepository.save(admin);
        return "Admin created successfully";
    }

    // LOGIN
    public AuthResponseDto authenticate(AuthDto authDTO) {
        User user = userRepository.findByUsername(authDTO.getUsername())
                .orElseThrow(() -> new UsernameNotFoundException("Username not found"));

        if (!passwordEncoder.matches(authDTO.getPassword(), user.getPassword())) {
            throw new BadCredentialsException("Wrong password");
        }

        // ⚡ Generate token with role claim
        String token = jwtUtil.generateToken(user.getUsername(), user.getRole().name());

        return new AuthResponseDto(
                token,
                user.getRole().name(),
                user.getId()
        );
    }


}