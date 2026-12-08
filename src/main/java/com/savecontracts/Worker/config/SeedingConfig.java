package com.savecontracts.Worker.config;

import com.savecontracts.Worker.entities.Department;
import com.savecontracts.Worker.entities.HourContract;
import com.savecontracts.Worker.entities.Worker;
import com.savecontracts.Worker.entities.WorkerLevel;
import com.savecontracts.Worker.repositories.DepartmentRepositories;
import com.savecontracts.Worker.repositories.WorkerRepositories;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Configuration
public class SeedingConfig implements CommandLineRunner {

    @Autowired
    private DepartmentRepositories departmentRepositories;

    @Autowired
    private WorkerRepositories workerRepositories;

    @Transactional
    @Override
    public void run(String... args) throws Exception {
        Department dept = new Department("Design");

        dept = departmentRepositories.save(dept);

        Worker worker = new Worker("Alex", WorkerLevel.MID_LEVEL, 1200.0, dept);

        worker = workerRepositories.save(worker);

        HourContract contract1 = new HourContract(LocalDate.of(2018, 8, 20), 50.0, 20);
        HourContract contract2 = new HourContract(LocalDate.of(2018, 6, 13), 30.0, 18);
        HourContract contract3 = new HourContract(LocalDate.of(2018, 8, 25), 80.0, 10);

        worker.addContract(contract1);
        worker.addContract(contract2);
        worker.addContract(contract3);
    }
}
