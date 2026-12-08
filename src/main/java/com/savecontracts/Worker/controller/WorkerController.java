package com.savecontracts.Worker.controller;


import com.savecontracts.Worker.dto.WorkerIncomeDTO;
import com.savecontracts.Worker.entities.Worker;
import com.savecontracts.Worker.repositories.WorkerRepositories;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value = "/workers")
public class WorkerController {
    @Autowired
    private WorkerRepositories workerRepository;

    @GetMapping(value = "/{id}/income/{year}/{mounth}")
    public WorkerIncomeDTO getIncome(@PathVariable Long id, @PathVariable Integer year, @PathVariable Integer mounth ){
        Worker worker = workerRepository.findById(id).get();

        return new WorkerIncomeDTO(worker.getName(), worker.getDepartment().getName(), worker.income(year, mounth));
    }
}
