package com.anoman.mechinerepair.service.machinecategory;

import com.anoman.mechinerepair.model.machinecategory.MachineCategory;

import java.util.List;

public interface MachineCategoryService {

    Boolean register(String name, String desc);

    Boolean update(Integer id, String name, String desc);

    List<MachineCategory> findAll();

    List<MachineCategory> findByContaint(String keyword);

}
