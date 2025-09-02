package com.company.api.services;

import com.company.api.entities.Employee;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import com.company.api.repositories.EmployeeRepository;
import com.company.api.services.exceptions.DatabaseException;
import com.company.api.services.exceptions.ResourceNotFoundException;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> findAll() {
        return employeeRepository.findAll();
    }

    public Employee findById(Long id) {
        Optional<Employee> employee = employeeRepository.findById(id);
        return employee.get();
    }

    public Employee insert(Employee obj){
        return employeeRepository.save(obj);
    }

    public void delete(Long id){
        employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(id));
        try{
            employeeRepository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new DatabaseException(e.getMessage());
        }

    }

    public Employee update(Long id, Employee obj){
        try{
            Employee entity = employeeRepository.getReferenceById(id);
            updateData(entity, obj);
            return employeeRepository.save(entity);
        } catch (EntityNotFoundException e){
            throw new ResourceNotFoundException(id);
        }
    }

    private void updateData(Employee entity, Employee obj) {
        entity.setName(obj.getName());
        entity.setEmail(obj.getEmail());
        entity.setAddress(obj.getAddress());
        entity.setHireDate(obj.getHireDate());
        entity.setSalary(obj.getSalary());
    }
}
