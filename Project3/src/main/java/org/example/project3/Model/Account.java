package org.example.project3.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Entity
public class Account {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false)
    private String accountNumber;

    @Column(columnDefinition = "decimal(10,2) not null")
    private Double balance;

    @Column(columnDefinition = "boolean default false")
    private Boolean isActive;

    @ManyToOne
    @JsonIgnore
    private Customer customer;
}
