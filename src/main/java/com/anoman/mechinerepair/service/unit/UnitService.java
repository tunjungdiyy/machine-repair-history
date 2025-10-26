package com.anoman.mechinerepair.service.unit;

import com.anoman.mechinerepair.model.unit.Unit;

import java.util.List;

public interface UnitService {

    Boolean register(String name, String description);

    Boolean update(Integer id, String name, String description);

    List<Unit> findAll();

    List<Unit> findByContain(String keywor);
}
