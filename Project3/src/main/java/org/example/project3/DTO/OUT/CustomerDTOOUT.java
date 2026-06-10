package org.example.project3.DTO.OUT;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
public class CustomerDTOOUT {
    private String username;
    private String name;
    private String email;
    private String phoneNumber;
}
