package org.example.project3.DTO.IN;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmployeeDTOIN {
    @NotEmpty(message = "Username cannot be null")
    @Size(min = 4, max = 10, message = "Username length must be between 4 to 10 character")
    private String username;

    @NotEmpty(message = "Password cannot be null")
    private String password;

    @NotEmpty(message = "Name cannot be null")
    @Size(min = 2, max = 20, message = "Name length must be between 2 to 20 character")
    private String name;

    @NotEmpty(message = "Email cannot be null")
    @Email
    private String email;

    @NotEmpty(message = "Position cannot be null")
    private String position;

    @NotNull(message = "Salary cannot be null")
    @Positive
    private Double salary;
}
