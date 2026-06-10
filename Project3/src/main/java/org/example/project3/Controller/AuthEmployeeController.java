package org.example.project3.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiResponse;
import org.example.project3.DTO.IN.EmployeeDTOIN;
import org.example.project3.Model.Employee;
import org.example.project3.Service.AuthEmployeeService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/employee")
@RequiredArgsConstructor
public class AuthEmployeeController {
    private final AuthEmployeeService authEmployeeService;

    //Add, all
    @PostMapping("/register")
    public ResponseEntity<?> employeeRegister(@RequestBody @Valid EmployeeDTOIN employeeDTOIN) {
        authEmployeeService.employeeRegister(employeeDTOIN);
        return ResponseEntity.ok(new ApiResponse("Employee registered successfully"));
    }

    //Get, admin
    @GetMapping("/get")
    public ResponseEntity<?> getEmployees() {
        return ResponseEntity.ok(authEmployeeService.getEmployees());
    }

    //Update, admin
    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateEmployee(@PathVariable Integer id, @RequestBody Employee employee) {
        authEmployeeService.updateEmployee(id, employee);
        return ResponseEntity.ok(new ApiResponse("Employee updated successfully"));
    }

    //Delete, admin
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEmployee(@PathVariable Integer id) {
        authEmployeeService.deleteEmployee(id);
        return ResponseEntity.ok(new ApiResponse("Employee deleted successfully"));
    }
}
