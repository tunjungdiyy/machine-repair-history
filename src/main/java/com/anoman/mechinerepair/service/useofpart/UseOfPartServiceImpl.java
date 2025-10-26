package com.anoman.mechinerepair.service.useofpart;

import com.anoman.mechinerepair.model.machinerepair.MachineRepair;
import com.anoman.mechinerepair.model.useofpart.UseOfPart;
import com.anoman.mechinerepair.repository.machinerepair.MachineRepairRepository;
import com.anoman.mechinerepair.repository.machinerepair.MachineRepairRepositoryImpl;
import com.anoman.mechinerepair.repository.sparepart.SparePartRepository;
import com.anoman.mechinerepair.repository.sparepart.SparePartRepositoryImpl;
import com.anoman.mechinerepair.repository.useofpart.UseOfPartRepository;
import com.anoman.mechinerepair.repository.useofpart.UseOfPartRepositoryImpl;
import com.anoman.mechinerepair.service.squence.SquenceService;
import com.anoman.mechinerepair.service.squence.SquenceServiceImpl;

import java.util.List;

public class UseOfPartServiceImpl implements UseOfPartService{

    SquenceService squenceService = new SquenceServiceImpl();
    UseOfPartRepository useOfPartRepository = new UseOfPartRepositoryImpl();
    MachineRepairRepository machineRepairRepository = new MachineRepairRepositoryImpl();
    SparePartRepository sparePartRepository = new SparePartRepositoryImpl();

    @Override
    public Boolean register(Integer machineRepairId, Integer partId, Double qty) {
        if (machineRepairId == null || partId == null || qty == null) {
            return false;
        } else {
            MachineRepair machineRepair = machineRepairRepository.findById(machineRepairId);

            String code = squenceService.generatorid("repair_use_part", "UOP", machineRepair.getEndDate(), "Use Of Part");

            if (!code.isBlank()) {

                UseOfPart useOfPart = new UseOfPart();
                useOfPart.setCode(code);
                useOfPart.setSparePart(sparePartRepository.findByid(partId));
                useOfPart.setMachineRepair(machineRepair);
                useOfPart.setQty(qty);

                useOfPartRepository.create(useOfPart);

                return true;

            } else {
                return false;
            }

        }
    }

    @Override
    public Boolean delete(Integer repairId) {
        if (repairId == null){
            return  false;
        } else {
            useOfPartRepository.delete(repairId);
            return true;
        }
    }

    @Override
    public List<UseOfPart> findByDate(Long from, Long to) {
        return useOfPartRepository.findByDateRepair(from, to);
    }

    @Override
    public List<UseOfPart> findByPartAndDate(String partName, Long from, Long to) {
        return useOfPartRepository.findByPartAndDate(partName, from, to);
    }

    @Override
    public List<UseOfPart> findByPartContainAndDate(String keyword, Long from, Long to) {
        return useOfPartRepository.findByPartContainAndDate(keyword, from, to);
    }

    @Override
    public List<UseOfPart> findByIdRepair(Integer id) {
        return useOfPartRepository.findByIdRepair(id);
    }
}
