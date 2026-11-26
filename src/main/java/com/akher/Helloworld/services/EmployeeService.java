package com.akher.Helloworld.services;

import com.akher.Helloworld.dto.EmployeeRequest;
import com.akher.Helloworld.dto.EmployeeResponse;
import com.akher.Helloworld.model.Department;
import com.akher.Helloworld.model.Employee;
import com.akher.Helloworld.repostory.DepartmentRepository;
import com.akher.Helloworld.repostory.EmployeeRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final DepartmentRepository departmentRepository;

    public EmployeeService(EmployeeRepository employeeRepository,DepartmentRepository departmentRepository) {
        this.employeeRepository = employeeRepository;
        this.departmentRepository=departmentRepository;
    }

    public EmployeeResponse saveEmployee(EmployeeRequest request) {

        Employee employee = new Employee();
        employee.setAddress(request.getAddress());
        employee.setName(request.getName());

        Department department = departmentRepository
                .findById(request.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        employee.setDepartment(department);
        Employee savedEmployee = employeeRepository.save(employee);
        return new EmployeeResponse(
                savedEmployee.getId(),
                savedEmployee.getName(),
                savedEmployee.getDepartment().getId(),
                savedEmployee.getDepartment().getName(),
                savedEmployee.getAddress()
        );
    }

    public List<EmployeeResponse> getAllEmployees() {

        return employeeRepository.findAll()
                .stream()
                .map(employee -> new EmployeeResponse(
                        employee.getId(),
                        employee.getName(),
                        employee.getDepartment().getId(),
                        employee.getDepartment().getName(),
                        employee.getAddress()
                ))
                .toList();
    }

    public EmployeeResponse getEmployeeById(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        return new EmployeeResponse(
                employee.getId(),
                employee.getName(),
                employee.getDepartment().getId(),
                employee.getDepartment().getName(),
                employee.getAddress()
        );
    }

    public EmployeeResponse updateEmployee(Long id, EmployeeRequest request) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        employee.setName(request.getName());
        employee.setAddress(request.getAddress());

        Department department = departmentRepository
                .findById(request.getDepartmentId())
                .orElseThrow(() -> new RuntimeException("Department not found"));

        employee.setDepartment(department);

        Employee updatedEmployee = employeeRepository.save(employee);

        return new EmployeeResponse(
                updatedEmployee.getId(),
                updatedEmployee.getName(),
                updatedEmployee.getDepartment().getId(),
                updatedEmployee.getDepartment().getName(),
                updatedEmployee.getAddress()
        );
    }

    public void deleteEmployee(Long id) {

        Employee employee = employeeRepository.findById(id)
                .orElseThrow(()->new RuntimeException(("Employee not found")));
        employeeRepository.delete(employee);
    }
}
