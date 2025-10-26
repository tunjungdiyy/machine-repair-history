package com.anoman.mechinerepair.service.machinerepair;

import com.anoman.mechinerepair.model.machine.Machine;
import com.anoman.mechinerepair.model.machinerepair.MachineRepair;

import java.util.List;

public interface MachineRepairService {

    MachineRepair register(Machine machine, Long startDate, Long endDate, String team, String description);

    boolean delete(Integer id);

    List<MachineRepair> findbyMachine(Machine machine, Long from, Long to);

    List<MachineRepair> findByCategoryMachine(String categoryName, Long from, Long to);

    List<MachineRepair> findAllByDate(Long from, Long to);

    List<MachineRepair> findByNumberMachineContain(String keyword, Long from, Long to);

    List<MachineRepair> findByCategoryMachineContain(String keyword, Long from, Long to);

}
