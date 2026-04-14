package com.example.demo.repository;

import com.example.demo.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee, Long> {

    List<Employee> findByDepartmentId(Long deptId);
    List<Employee> findByPosition(String position);
    List<Employee> findBySalaryGreaterThan(Double salary);
    List<Employee> findBySalaryBetween(Double min, Double max);
    List<Employee> findByNameContainingIgnoreCase(String keyword);
    List<Employee> findByDepartmentName(String deptName);
    List<Employee> findByPositionAndDepartmentId(String pos, Long deptId);

    // JPQL: uses Entity name 'Employee' and field name 'salary'
    @Query("SELECT e FROM Employee e WHERE e.salary > :minSalary")
    List<Employee> findHighEarners(@Param("minSalary") Double minSalary);
    // Search by name OR email (JPQL)
    @Query("SELECT e FROM Employee e WHERE " +
            "LOWER(e.name) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(e.email) LIKE LOWER(CONCAT('%', :keyword, '%'))")
    List<Employee> searchByKeyword(@Param("keyword") String keyword);
    // Count employees in a department (JPQL)
    @Query("SELECT COUNT(e) FROM Employee e WHERE e.department.id = :deptId")
    Long countByDepartmentId(@Param("deptId") Long deptId);
    // Get employees with their department (JOIN FETCH avoids N+1 problem)
    @Query("SELECT DISTINCT e FROM Employee e JOIN FETCH e.department")
    List<Employee> findAllWithDepartment();


    // Native SQL: uses actual table name 'employees'
    @Query(value = "SELECT * FROM employees WHERE salary > :minSalary",
            nativeQuery = true)
    List<Employee> findHighEarnersNative(@Param("minSalary") Double minSalary);
// Complex native query with JOIN
    @Query(value = "SELECT e.*, d.name AS dept_name " +
            "FROM employees e " +
            "JOIN departments d ON e.department_id = d.id " +
            "WHERE d.name = :deptName",
            nativeQuery = true)
    List<Employee> findByDeptName(@Param("deptName") String deptName);
    // Aggregation with GROUP BY (native)
    @Query(value = "SELECT d.name, COUNT(e.id) as emp_count, AVG(e.salary) " +
            "FROM departments d " +
            "LEFT JOIN employees e ON d.id = e.department_id " +
            "GROUP BY d.id, d.name",
            nativeQuery = true)
    List<Object[]> getDepartmentStats();
}
