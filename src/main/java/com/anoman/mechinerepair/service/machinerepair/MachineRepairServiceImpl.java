package com.anoman.mechinerepair.service.machinerepair;

import com.anoman.mechinerepair.model.machine.Machine;
import com.anoman.mechinerepair.model.machinerepair.MachineRepair;
import com.anoman.mechinerepair.repository.machinerepair.MachineRepairRepository;
import com.anoman.mechinerepair.repository.machinerepair.MachineRepairRepositoryImpl;
import com.anoman.mechinerepair.service.squence.SquenceService;
import com.anoman.mechinerepair.service.squence.SquenceServiceImpl;

import java.util.List;

public class MachineRepairServiceImpl implements MachineRepairService{

    MachineRepairRepository machineRepairRepository = new MachineRepairRepositoryImpl();
    SquenceService squenceService = new SquenceServiceImpl();

    @Override
    public MachineRepair register(Machine machine, Long startDate, Long endDate, String team, String description) {
        if (machine.getId() == null || startDate == null || endDate == null || team.isBlank() || description.isBlank()) {
            return null;
        } else {
            String code = squenceService.generatorid("machine_repair", "MR", endDate, "Machine Repair");

            if (code.isEmpty()) {
                return null;
            } else {
                MachineRepair machineRepair = new MachineRepair();
                machineRepair.setCode(code);
                machineRepair.setMachine(machine);
                machineRepair.setStardate(startDate);
                machineRepair.setEndDate(endDate);
                machineRepair.setTeam(team);
                machineRepair.setDescription(description);

                machineRepairRepository.create(machineRepair);

                return machineRepairRepository.findByCode(machineRepair.getCode());
            }
        }
    }

    @Override
    public boolean delete(Integer id) {
        if (id != null) {

            machineRepairRepository.delete(id);

            return  true;

        } else {
            return false;
        }
    }

    @Override
    public List<MachineRepair> findbyMachine(Machine machine, Long from, Long to) {
        return machineRepairRepository.findbyMachine(machine.getId(), from, to);
    }

    @Override
    public List<MachineRepair> findByCategoryMachine(String categoryName, Long from, Long to) {
        return machineRepairRepository.findByCategoryMechine(categoryName, from, to);
    }

    @Override
    public List<MachineRepair> findAllByDate(Long from, Long to) {
        return machineRepairRepository.findAllByDate(from, to);
    }

    @Override
    public List<MachineRepair> findByNumberMachineContain(String keyword, Long from, Long to) {
        return machineRepairRepository.findByMachineNumberContain(keyword, from, to);
    }

    @Override
    public List<MachineRepair> findByCategoryMachineContain(String keyword, Long from, Long to) {
        return machineRepairRepository.findBycategoryMachineContain(keyword, from, to);
    }
}
