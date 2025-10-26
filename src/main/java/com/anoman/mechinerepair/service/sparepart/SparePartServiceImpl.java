package com.anoman.mechinerepair.service.sparepart;

import com.anoman.mechinerepair.model.sparepart.SparePart;
import com.anoman.mechinerepair.model.unit.Unit;
import com.anoman.mechinerepair.repository.sparepart.SparePartRepository;
import com.anoman.mechinerepair.repository.sparepart.SparePartRepositoryImpl;
import com.anoman.mechinerepair.repository.unit.UnitRepository;
import com.anoman.mechinerepair.repository.unit.UnitRepositoryImpl;
import com.anoman.mechinerepair.service.squence.SquenceService;
import com.anoman.mechinerepair.service.squence.SquenceServiceImpl;

import java.util.List;

public class SparePartServiceImpl implements SparePartService{

    SparePartRepository sparePartRepository = new SparePartRepositoryImpl();
    UnitRepository unitRepository = new UnitRepositoryImpl();
    SquenceService squenceService = new SquenceServiceImpl();

    @Override
    public Boolean register(String name, String description, String unitName) {
        if (name.isBlank() || unitName.isBlank()) {
            return  false;
        } else {
            if (sparePartRepository.findByName(name.toUpperCase()).getId() == null) {

                String code = squenceService.generatorid("spare_part", "SP", 0L, "spare part");

                if (!code.isEmpty()) {

                    Unit unit = unitRepository.findByName(unitName);

                    SparePart part = new SparePart();
                    part.setPartCode(code);
                    part.setPartName(name);
                    part.setUnit(unit);
                    part.setDescription(description);

                    sparePartRepository.create(part);

                    return true;

                } else {
                    return false;
                }

            } else {
                return false;
            }
        }
    }

    @Override
    public Boolean update(Integer id, String name, String description, String unitName) {

        SparePart existing = sparePartRepository.findByid(id);

        if (!existing.getPartCode().isEmpty()) {

            SparePart duplicate = sparePartRepository.findByName(name);

            if (duplicate.getId() == null) {

                SparePart part = new SparePart();
                part.setId(existing.getId());
                part.setPartName(name);
                part.setDescription(description);
                Unit unit = unitRepository.findByName(unitName);
                part.setUnit(unit);

                sparePartRepository.update(part);
                return true;

            } else {
                if (!duplicate.getId().equals(existing.getId())) {
                    return false;
                } else {
                    SparePart part = new SparePart();
                    part.setId(existing.getId());
                    part.setPartName(name);
                    part.setDescription(description);
                    Unit unit = unitRepository.findByName(unitName);
                    part.setUnit(unit);

                    sparePartRepository.update(part);
                    return true;
                }
            }

        } else {
            return false;
        }
    }

    @Override
    public List<SparePart> findAll() {
        return sparePartRepository.findAll();
    }

    @Override
    public List<SparePart> findByContain(String keyword) {
        return sparePartRepository.findByContain(keyword);
    }

    @Override
    public SparePart findByName(String name) {
        return sparePartRepository.findByName(name);
    }
}
