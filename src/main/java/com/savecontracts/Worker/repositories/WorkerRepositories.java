package com.savecontracts.Worker.repositories;

import com.savecontracts.Worker.entities.Department;
import com.savecontracts.Worker.entities.Worker;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WorkerRepositories extends JpaRepository<Worker, Long> {
}
