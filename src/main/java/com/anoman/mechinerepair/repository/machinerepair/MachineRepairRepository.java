package com.anoman.mechinerepair.repository.machinerepair;

import com.anoman.mechinerepair.model.machinecategory.MachineCategory;
import com.anoman.mechinerepair.model.machinerepair.MachineRepair;

import java.util.List;

public interface MachineRepairRepository {

    void create(MachineRepair repair);

    void update(MachineRepair repair);

    void delete(Integer idDelete);

    List<MachineRepair> findAll();

    List<MachineRepair> findbyMachine(Integer idMachine, Long fromDate, Long toDate);

    List<MachineRepair> findByCategoryMechine(String caegoryName, Long fromDate, Long toDate);

    List<MachineRepair> findAllByDate(Long fromDate, Long toDate);

    MachineRepair findById(Integer idMachineepair);

    MachineRepair findByCode(String code);

    List<MachineRepair> findByMachineNumberContain(String keyword, Long fromdate, Long toDate);

    List<MachineRepair> findBycategoryMachineContain(String keyword, Long fromdate, Long toDate);

}
