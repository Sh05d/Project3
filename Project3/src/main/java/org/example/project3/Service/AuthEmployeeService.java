package org.example.project3.Service;

import lombok.RequiredArgsConstructor;
import org.example.project3.Api.ApiException;
import org.example.project3.DTO.IN.EmployeeDTOIN;
import org.example.project3.DTO.OUT.EmployeeDTOOUT;
import org.example.project3.Model.Employee;
import org.example.project3.Model.User;
import org.example.project3.Repository.AuthRepository;
import org.example.project3.Repository.EmployeeRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthEmployeeService {
    private final AuthRepository authRepository;
    private final EmployeeRepository employeeRepository;

    public void employeeRegister(EmployeeDTOIN employeeDTOIN){
        String hashPassword = new BCryptPasswordEncoder().encode(employeeDTOIN.getPassword());

        User user = new User();
        user.setUsername(employeeDTOIN.getUsername());
        user.setPassword(hashPassword);
        user.setName(employeeDTOIN.getName());
        user.setEmail(employeeDTOIN.getEmail());
        user.setRole("EMPLOYEE");

        Employee employee = new Employee();
        employee.setPosition(employeeDTOIN.getPosition());
        employee.setSalary(employeeDTOIN.getSalary());
        employee.setUser(user);

        authRepository.save(user);
        employeeRepository.save(employee);
    }

    public List<EmployeeDTOOUT> getEmployees(){
        List<EmployeeDTOOUT> employeeDTOOUTS = new ArrayList<>();
        for(Employee employee: employeeRepository.findAll()){
            employeeDTOOUTS.add(convertToDTO(employee));
        }
        return employeeDTOOUTS;
    }

    public void updateEmployee(Integer id, EmployeeDTOIN employeeDTOIN) {
        Employee oldEmployee = findEmployee(id);

        User user = authRepository.findUserById(id);

        String hashPassword = new BCryptPasswordEncoder().encode(employeeDTOIN.getPassword());

        user.setUsername(employeeDTOIN.getUsername());
        user.setPassword(hashPassword);
        user.setName(employeeDTOIN.getName());
        user.setEmail(employeeDTOIN.getEmail());

        oldEmployee.setPosition(employeeDTOIN.getPosition());
        oldEmployee.setSalary(employeeDTOIN.getSalary());
        oldEmployee.setUser(user);

        authRepository.save(user);
        employeeRepository.save(oldEmployee);
    }

    public void deleteEmployee(Integer id) {
        Employee employee = findEmployee(id);
        authRepository.delete(employee.getUser());
    }

    public Employee findEmployee(Integer id){
        Employee employee = employeeRepository.findEmployeeById(id);
        if (employee == null) {
            throw new ApiException("Employee not found");
        }
        return employee;
    }

    public EmployeeDTOOUT convertToDTO(Employee employee) {
        return new EmployeeDTOOUT(employee.getUser().getUsername(),
                employee.getUser().getName(),
                employee.getUser().getEmail(),
                employee.getPosition(),
                employee.getSalary());
    }

}
