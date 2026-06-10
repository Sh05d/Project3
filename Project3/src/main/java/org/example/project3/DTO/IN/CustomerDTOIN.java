package org.example.project3.DTO.IN;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CustomerDTOIN {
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

    @NotEmpty(message = "Phone number cannot be null")
    @Pattern(regexp = "^05\\d{8}$", message = "Phone number must start with 05 and be 10 digits")
    private String phoneNumber;
}
