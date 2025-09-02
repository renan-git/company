package com.company.api.services;

import com.company.api.entities.Department;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import com.company.api.repositories.DepartmentRepository;
import com.company.api.services.exceptions.DatabaseException;
import com.company.api.services.exceptions.ResourceNotFoundException;

import java.util.List;
import java.util.Optional;

@Service
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Department> findAll() {
        return departmentRepository.findAll();
    }

    public Department findById(Long id) {
        Optional<Department> department = departmentRepository.findById(id);
        return department.get();
    }

    public Department insert(Department obj){
        return departmentRepository.save(obj);
    }

    public void delete(Long id){
        departmentRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException(id));
        try{
            departmentRepository.deleteById(id);
        } catch (DataIntegrityViolationException e) {
            throw new DatabaseException(e.getMessage());
        }

    }

    public Department update(Long id, Department obj){
        try{
            Department entity = departmentRepository.getReferenceById(id);
            updateData(entity, obj);
            return departmentRepository.save(entity);
        } catch (EntityNotFoundException e){
            throw new ResourceNotFoundException(id);
        }
    }

    private void updateData(Department entity, Department obj) {
        entity.setName(obj.getName());
    }
}
