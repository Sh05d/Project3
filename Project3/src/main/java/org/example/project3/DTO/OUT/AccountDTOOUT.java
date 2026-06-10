package org.example.project3.DTO.OUT;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
public class AccountDTOOUT {
    private String accountNumber;
    private Double balance;
    private Boolean isActive;
}
