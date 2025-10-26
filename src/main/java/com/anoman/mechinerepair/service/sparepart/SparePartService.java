package com.anoman.mechinerepair.service.sparepart;

import com.anoman.mechinerepair.model.sparepart.SparePart;

import java.util.List;

public interface SparePartService {

    Boolean register(String name, String description, String unitName);

    Boolean update(Integer id, String name , String description, String unitName);

    List<SparePart> findAll();

    List<SparePart> findByContain(String keyword);

    SparePart findByName(String name);

}
