package com.challenge.api.service;

import com.challenge.api.dto.CreateEmployeeRequest;
import com.challenge.api.model.Employee;
import com.challenge.api.model.EmployeeImpl;
import java.time.Instant;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.UUID;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private final LinkedHashMap<UUID, Employee> employees = new LinkedHashMap<>();

    public EmployeeServiceImpl() {
        // populate 3 mock employees inside the constructorr
        EmployeeImpl emp1 = new EmployeeImpl();
        emp1.setUuid(UUID.randomUUID());
        emp1.setFirstName("Atharv");
        emp1.setLastName("Navle");
        emp1.setFullName("Atharv Navle");
        emp1.setSalary(80000);
        emp1.setAge(21);
        emp1.setJobTitle("Software Engineer");
        emp1.setEmail("atharv.navle@example.com");
        emp1.setContractHireDate(Instant.now());
        employees.put(emp1.getUuid(), emp1);

        EmployeeImpl emp2 = new EmployeeImpl();
        emp2.setUuid(UUID.randomUUID());
        emp2.setFirstName("Neel");
        emp2.setLastName("Walke");
        emp2.setFullName("Neel Walke");
        emp2.setSalary(60000);
        emp2.setAge(20);
        emp2.setJobTitle("Data Analyst");
        emp2.setEmail("neel.walke@example.com");
        emp2.setContractHireDate(Instant.now());
        employees.put(emp2.getUuid(), emp2);

        EmployeeImpl emp3 = new EmployeeImpl();
        emp3.setUuid(UUID.randomUUID());
        emp3.setFirstName("Het");
        emp3.setLastName("Patel");
        emp3.setFullName("Het Patel");
        emp3.setSalary(30000);
        emp3.setAge(24);
        emp3.setJobTitle("UX Designer");
        emp3.setEmail("het.patel@example.com");
        emp3.setContractHireDate(Instant.now());
        employees.put(emp3.getUuid(), emp3);
    }

    @Override
    public List<Employee> getAllEmployees() {
        return new ArrayList<>(employees.values());
    }

    @Override
    public Employee getEmployeeByUuid(UUID uuid) {
        Employee employee = employees.get(uuid);
        if (employee == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Employee not found with UUID: " + uuid);
        }
        return employee;
    }

    @Override
    public Employee createEmployee(CreateEmployeeRequest request) {
        EmployeeImpl newEmployee = new EmployeeImpl();
        newEmployee.setUuid(UUID.randomUUID());
        newEmployee.setFirstName(request.getFirstName());
        newEmployee.setLastName(request.getLastName());
        newEmployee.setFullName(request.getFirstName() + " " + request.getLastName());
        newEmployee.setSalary(request.getSalary());
        newEmployee.setAge(request.getAge());
        newEmployee.setJobTitle(request.getJobTitle());
        newEmployee.setEmail(request.getEmail());
        newEmployee.setContractHireDate(Instant.now());

        employees.put(newEmployee.getUuid(), newEmployee);
        return newEmployee;
    }
}
