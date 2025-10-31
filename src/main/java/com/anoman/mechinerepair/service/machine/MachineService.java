package com.anoman.mechinerepair.service.machine;

import com.anoman.mechinerepair.model.machine.Machine;

import java.util.List;

public interface MachineService {

    Boolean register(String categoryName, String machineNumber, String brand, String spec);

    Boolean update(String categoryName, String machineNumber, String brand, String spec, String status, Integer id);

    List<Machine> findALl();

    List<Machine> findByBrand(String keyword);

    List<Machine> findBySpec(String keyword);

    List<Machine> findByCategory(String categoryName);

    List<Machine> findByCategoryAndBrand(String categoryName, String keyword);

    List<Machine> findByCategiryAndSpec(String categoryName, String keyword);

    List<Machine> findByCategoryAndStatus(String categoryName, String status);

    Machine findById(Integer id);

    List<Machine> findBynumberContain(String keyword);

    List<Machine> findByStatus(String status);

    List<Machine> findAllBynumberContain(String keyword);

}
