package com.domain.employees.service;

import com.domain.employees.dto.EmployeeRequest;
import com.domain.employees.dto.EmployeeResponse;
import com.domain.employees.exception.EmployeeNotFoundException;
import com.domain.employees.mapper.EmployeeMapper;
import com.domain.employees.model.Employee;
import com.domain.employees.repository.EmployeeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;


@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class EmployeeServiceImpl implements EmployeeService {

    private final EmployeeRepository employeeRepository;
    private final EmployeeMapper employeeMapper;

    @Override
    public List<EmployeeResponse> findAll() {
        return employeeRepository.findAll().stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    public EmployeeResponse findById(Long id) {
        return employeeMapper.toResponse(getEmployee(id));
    }

    @Override
    public List<EmployeeResponse> searchByName(String name) {
        return employeeRepository.searchByName(name).stream()
                .map(employeeMapper::toResponse)
                .toList();
    }

    @Override
    @Transactional
    public EmployeeResponse create(EmployeeRequest request) {
        Employee savedEmployee = employeeRepository.save(employeeMapper.toEntity(request));
        return employeeMapper.toResponse(savedEmployee);
    }

    @Override
    @Transactional
    public EmployeeResponse update(Long id, EmployeeRequest request) {
        Employee employee = getEmployee(id);
        employeeMapper.updateEntity(employee, request);
        return employeeMapper.toResponse(employeeRepository.save(employee));
    }

    @Override
    @Transactional
    public void delete(Long id) {
        employeeRepository.delete(getEmployee(id));
    }

    private Employee getEmployee(Long id) {
        return employeeRepository.findById(id).orElseThrow(() -> new EmployeeNotFoundException(id));
    }
}
