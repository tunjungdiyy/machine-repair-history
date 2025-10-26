package com.anoman.mechinerepair.repository.unit;

import com.anoman.mechinerepair.model.unit.Unit;

import java.util.List;

public interface UnitRepository {

    void create(Unit unit);

    void  update(Unit unit);

    void delete(Integer id);

    List<Unit> findAll();

    Unit findByName(String name);

    List<Unit> findByNameContain(String keyword);

    Unit findById(Integer id);
}
