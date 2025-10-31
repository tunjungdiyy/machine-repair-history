package com.anoman.mechinerepair.service.machine;

import com.anoman.mechinerepair.model.machine.Machine;
import com.anoman.mechinerepair.repository.machine.MachineRepository;
import com.anoman.mechinerepair.repository.machine.MachineRepositoryImpl;
import com.anoman.mechinerepair.repository.machinecategory.MachineCategoryRepository;
import com.anoman.mechinerepair.repository.machinecategory.MachineCategoryRepositoryImpl;
import com.anoman.mechinerepair.service.squence.SquenceService;
import com.anoman.mechinerepair.service.squence.SquenceServiceImpl;

import java.util.List;

public class MachineServiceImpl implements MachineService{

    MachineRepository machineRepository = new MachineRepositoryImpl();
    MachineCategoryRepository machineCategoryRepository = new MachineCategoryRepositoryImpl();
    SquenceService squenceService = new SquenceServiceImpl();

    @Override
    public Boolean register(String categoryName, String machineNumber, String brand, String spec) {
        if (categoryName.isBlank() || machineNumber.isBlank()) {
            return  false;
        } else {
            String code = squenceService.generatorid("machine", "M", 0L, "Machine");

            if (!code.isBlank()) {

                Machine machine = new Machine();
                machine.setMechienCode(code);
                machine.setMachineCategory(machineCategoryRepository.findByName(categoryName));
                machine.setMachineNumber(machineNumber);
                machine.setBrand(brand);
                machine.setSpec(spec);

                machineRepository.create(machine);

                return  true;

            } else {
                return false;
            }
        }
    }

    @Override
    public Boolean update(String categoryName, String machineNumber, String brand, String spec, String status, Integer id) {
        if (categoryName.isBlank() || machineNumber.isBlank() || id == null) {
            return false;
        } else {
            Machine machine = new Machine();
            machine.setId(id);
            machine.setMachineCategory(machineCategoryRepository.findByName(categoryName));
            machine.setMachineNumber(machineNumber);
            machine.setBrand(brand);
            machine.setSpec(spec);
            machine.setStatus(status);

            machineRepository.update(machine);

            return true;
        }
    }

    @Override
    public List<Machine> findALl() {
        return machineRepository.findAll();
    }

    @Override
    public List<Machine> findByBrand(String keyword) {
        return machineRepository.findByBrand(keyword);
    }

    @Override
    public List<Machine> findBySpec(String keyword) {
        return machineRepository.findBySpec(keyword);
    }

    @Override
    public List<Machine> findByCategory(String categoryName) {
        return machineRepository.findByCategory(categoryName);
    }

    @Override
    public List<Machine> findByCategoryAndBrand(String categoryName, String keyword) {
        return machineRepository.findbyCategoryAndBrand(categoryName, keyword);
    }

    @Override
    public List<Machine> findByCategiryAndSpec(String categoryName, String keyword) {
        return machineRepository.findByCategoryAndSpec(categoryName, keyword);
    }

    @Override
    public List<Machine> findByCategoryAndStatus(String categoryName, String status) {
        return machineRepository.findByCategoryAndStatus(categoryName, status);
    }

    @Override
    public Machine findById(Integer id) {
        return machineRepository.findByID(id);
    }

    @Override
    public List<Machine> findBynumberContain(String keyword) {
        return machineRepository.findByNumberMcContain(keyword);
    }

    @Override
    public List<Machine> findByStatus(String status) {
        return machineRepository.findbyStatus(status);
    }

    @Override
    public List<Machine> findAllBynumberContain(String keyword) {
        return machineRepository.findAllByNumberMcContain(keyword);
    }
}
