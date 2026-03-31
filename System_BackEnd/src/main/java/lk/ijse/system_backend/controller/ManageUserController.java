package lk.ijse.system_backend.controller;

import lk.ijse.system_backend.dto.RegisterDto;
import lk.ijse.system_backend.entity.Role;
import lk.ijse.system_backend.service.ManageUserService;
import lk.ijse.system_backend.service.UserService;
import lk.ijse.system_backend.util.APIResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/manage-users")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class ManageUserController {

    private final ManageUserService manageUserService;

    @GetMapping
    public ResponseEntity<APIResponse<List<RegisterDto>>> getAllUsers() {
        return ResponseEntity.ok(new APIResponse<>(200, "All users retrieved", manageUserService.getAllUsers()));
    }

    @PostMapping
    public ResponseEntity<APIResponse<RegisterDto>> addUser(@RequestBody RegisterDto dto) {
        return ResponseEntity.ok(
                new APIResponse<>(201, "User added", manageUserService.addUser(dto))
        );
    }

    @PutMapping("/{id}")
    public ResponseEntity<APIResponse<RegisterDto>> updateRole(@PathVariable Long id, @RequestParam Role role) {
        return ResponseEntity.ok(new APIResponse<>(200, "Role updated", manageUserService.updateRole(id, String.valueOf(role))));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<APIResponse<String>> deleteUser(@PathVariable Long id) {
        manageUserService.deleteUser(id);
        return ResponseEntity.ok(new APIResponse<>(200, "User deleted", null));
    }
}
