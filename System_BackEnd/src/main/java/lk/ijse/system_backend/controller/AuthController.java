package lk.ijse.system_backend.controller;

import lk.ijse.system_backend.dto.*;
import lk.ijse.system_backend.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/auth")
@CrossOrigin(origins = "*")
@RequiredArgsConstructor
public class AuthController {
    private final UserService userService;
    @PostMapping("/signup")
    public ResponseEntity<ApiResponse>saveUser(@RequestBody RegisterDto registerDTO){
        return ResponseEntity.ok(new ApiResponse(
                200,"user registered successfully",userService.saveUser(registerDTO)
        ));
    }
    @PostMapping("/signin")
    public ResponseEntity<ApiResponse>loginUser(@RequestBody AuthDto authDTO){
        return ResponseEntity.ok(new ApiResponse(
                200,"user logged in successfully",userService.authenticate(authDTO)
        ));
    }
}