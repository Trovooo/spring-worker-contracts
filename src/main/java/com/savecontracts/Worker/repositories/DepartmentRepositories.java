package com.savecontracts.Worker.repositories;

import com.savecontracts.Worker.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DepartmentRepositories extends JpaRepository<Department, Long> {
}
