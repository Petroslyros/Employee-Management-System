package com.ems.employmanagementsystem.service;

import com.ems.employmanagementsystem.core.exceptions.ResourceNotFoundException;
import com.ems.employmanagementsystem.dto.EmployeeDTO;
import com.ems.employmanagementsystem.mapper.EmployeeMapper;
import com.ems.employmanagementsystem.model.Employee;
import com.ems.employmanagementsystem.repository.EmployeeRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@AllArgsConstructor
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;


    @Override
    public EmployeeDTO createEmployee(EmployeeDTO employeeDTO) {

        Employee employee = employeeMapper.mapToEmployeeEntity(employeeDTO);

        Employee savedEmployee = employeeRepository.save(employee);

        return employeeMapper.mapToEmployeeDto(savedEmployee);
    }

    @Override
    public EmployeeDTO getEmployeeById(Long employeeId) {
      Employee employee =  employeeRepository.findById(employeeId).orElseThrow(() -> new ResourceNotFoundException("Employee does not exist with the given id " + employeeId));

      return employeeMapper.mapToEmployeeDto(employee);

    }

    @Override
    public List<EmployeeDTO> getAllEmployees() {
      List<Employee> employees = employeeRepository.findAll();

      return employees.stream().map(employeeMapper::mapToEmployeeDto).toList();
    }

    @Override
    public EmployeeDTO updateEmployee(Long employeeId, EmployeeDTO updatedEmployee) {

      Employee employee = employeeRepository.findById(employeeId)
              .orElseThrow(() -> new ResourceNotFoundException("Employee does not exist with given id: " + employeeId));

      employee.setFirstname(updatedEmployee.getFirstname());
      employee.setLastname(updatedEmployee.getLastname());
      employee.setEmail(updatedEmployee.getEmail());

      Employee updatedEmployeeObj = employeeRepository.save(employee);

      return employeeMapper.mapToEmployeeDto(updatedEmployeeObj);
    }

    @Override
    public void deleteEmployee(Long employeeId) {
        Employee employee = employeeRepository.findById(employeeId)
                .orElseThrow(() -> new ResourceNotFoundException("Employee does not exist with given id: " + employeeId));

        employeeRepository.deleteById(employeeId);
    }


}
