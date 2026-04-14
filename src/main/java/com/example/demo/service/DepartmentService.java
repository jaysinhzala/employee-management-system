package com.example.demo.service;

import com.example.demo.entity.Department;
import com.example.demo.repository.DepartmentRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class DepartmentService {

    @Autowired
    private DepartmentRepository departmentRepository;

    public List<Department> getAll() {
        return departmentRepository.findAll();
    }
    public Department create(Department dept) {
        if (departmentRepository.existsByName(dept.getName())) {
            throw new RuntimeException("Department already exists: " +
                    dept.getName());
        }
        log.info("Creating department: {}", dept.getName());
        return departmentRepository.save(dept);
    }
    public Department update(Long id, Department updated) {
        Department dept = departmentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Dept not found: " + id));
        dept.setName(updated.getName());
        dept.setLocation(updated.getLocation());
        return departmentRepository.save(dept);
    }

    public void delete(Long id) {
        departmentRepository.deleteById(id);
    }

}
