package com.anoman.mechinerepair.repository.machine;

import com.anoman.mechinerepair.model.machine.Machine;

import java.util.List;

public interface MachineRepository {

    void create(Machine machine);

    void update(Machine machine);

    void delete(Integer id);

    List<Machine> findAll();

    List<Machine> findByBrand(String keyword);

    List<Machine> findBySpec(String keyword);

    List<Machine> findByCategory(String categoryName);

    List<Machine> findbyCategoryAndBrand(String categoryName, String keyword);

    List<Machine> findByCategoryAndSpec(String categoryName, String keyword);

    List<Machine> findByCategoryAndStatus(String categoryName, String status);

    Machine findByID(Integer idMachine);

    List<Machine> findByNumberMcContain(String keyword);

    List<Machine> findbyStatus(String status);

    List<Machine> findAllByNumberMcContain(String keyword);

}
