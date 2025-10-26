package com.anoman.mechinerepair.repository.machinecategory;

import com.anoman.mechinerepair.model.machinecategory.MachineCategory;

import java.util.List;

public interface MachineCategoryRepository {

    void create (MachineCategory machineCategory);

    void update(MachineCategory machineCategory);

    void delete(Integer id);

    List<MachineCategory> findAll();

    List<MachineCategory> findByContaint(String keyword);

    MachineCategory findByName(String name);

    MachineCategory findByCode(String code);

    MachineCategory findById(Integer id);

}
