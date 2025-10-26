package com.anoman.mechinerepair.service.machinecategory;

import com.anoman.mechinerepair.model.machinecategory.MachineCategory;
import com.anoman.mechinerepair.repository.machinecategory.MachineCategoryRepository;
import com.anoman.mechinerepair.repository.machinecategory.MachineCategoryRepositoryImpl;
import com.anoman.mechinerepair.service.squence.SquenceService;
import com.anoman.mechinerepair.service.squence.SquenceServiceImpl;
import lombok.extern.slf4j.Slf4j;

import java.util.List;

@Slf4j
public class MachineCategoryServiceImpl implements MachineCategoryService{

    MachineCategoryRepository machineCategoryRepository = new MachineCategoryRepositoryImpl();
    SquenceService squenceService = new SquenceServiceImpl();


    @Override
    public Boolean register(String name, String desc) {

        if (machineCategoryRepository.findByName(name.toUpperCase()).getId() == null) {

            String code = squenceService.generatorid("machine_category", "MCC", 0L, "Machine Category");

            if (!code.isEmpty()) {

                MachineCategory category = new MachineCategory();
                category.setCode(code);
                category.setName(name);
                category.setDescription(desc);

                machineCategoryRepository.create(category);

                return true;

            } else {
                return false;
            }

        } else {
            return false;
        }
    }

    @Override
    public Boolean update(Integer id, String name, String desc) {

        MachineCategory existing = machineCategoryRepository.findById(id);

        if (!existing.getCode().isEmpty()) {
            // find duplicate name
            MachineCategory duplicate = machineCategoryRepository.findByName(name);
            if (duplicate.getId() == null) {

                MachineCategory machineCategory = new MachineCategory();
                machineCategory.setId(existing.getId());
                machineCategory.setName(name);
                machineCategory.setDescription(desc);

                machineCategoryRepository.update(machineCategory);

                return  true;

            } else {
                if (!duplicate.getId().equals(existing.getId())) {
                    // duplicate
                    return false;
                } else {
                    MachineCategory machineCategory = new MachineCategory();
                    machineCategory.setId(existing.getId());
                    machineCategory.setName(name);
                    machineCategory.setDescription(desc);

                    machineCategoryRepository.update(machineCategory);

                    return  true;
                }
            }

        } else {
            return false;
        }

    }

    @Override
    public List<MachineCategory> findAll() {
        return machineCategoryRepository.findAll();
    }

    @Override
    public List<MachineCategory> findByContaint(String keyword) {
        return machineCategoryRepository.findByContaint(keyword);
    }
}
