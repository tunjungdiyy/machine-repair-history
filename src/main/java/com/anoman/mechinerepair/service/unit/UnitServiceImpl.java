package com.anoman.mechinerepair.service.unit;

import com.anoman.mechinerepair.model.unit.Unit;
import com.anoman.mechinerepair.repository.unit.UnitRepository;
import com.anoman.mechinerepair.repository.unit.UnitRepositoryImpl;
import com.anoman.mechinerepair.service.squence.SquenceService;
import com.anoman.mechinerepair.service.squence.SquenceServiceImpl;

import java.util.List;

public class UnitServiceImpl implements UnitService{
    SquenceService squenceService = new SquenceServiceImpl();
    UnitRepository unitRepository = new UnitRepositoryImpl();

    @Override
    public Boolean register(String name, String description) {
        if (unitRepository.findByName(name).getId() == null) {

            String id = squenceService.generatorid("units", "U", 0L, "Unit");

            if (id != null) {

                Unit unit = new Unit();
                unit.setCode(id);
                unit.setUnitName(name);
                unit.setDescription(description);

                unitRepository.create(unit);

                return true;

            } else {
                return false;
            }

        } else {
            return false;
        }
    }

    @Override
    public Boolean update(Integer id, String name, String description) {

        Unit existing = unitRepository.findById(id);

        if (!existing.getCode().isEmpty()) {

            Unit duplicate = unitRepository.findByName(name);

            if (duplicate.getId() == null) {

                Unit unit = new Unit();
                unit.setId(existing.getId());
                unit.setUnitName(name);
                unit.setDescription(description);

                unitRepository.update(unit);

                return  true;
            } else {
                if (!duplicate.getId().equals(existing.getId())) {
                    return false;
                } else {
                    Unit unit = new Unit();
                    unit.setId(existing.getId());
                    unit.setUnitName(name);
                    unit.setDescription(description);

                    unitRepository.update(unit);

                    return  true;
                }
            }

        } else {
            return false;
        }

    }

    @Override
    public List<Unit> findAll() {
        return unitRepository.findAll();
    }

    @Override
    public List<Unit> findByContain(String keywor) {
        return unitRepository.findByNameContain(keywor);
    }
}
