package lk.ijse.system_backend.dto;

import lk.ijse.system_backend.entity.Role;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class RegisterDto {

    private Long id;
    private String username;
    private String password;
    private String role;

    public RegisterDto(Long id, String username, String password, Role role) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.role = role.name();
    }
}