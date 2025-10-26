package com.anoman.mechinerepair.repository.sparepart;

import com.anoman.mechinerepair.model.sparepart.SparePart;

import java.util.List;

public interface SparePartRepository {

    void create (SparePart part);

    void update (SparePart part);

    void delete (Integer idPart);

    List<SparePart> findAll();

    List<SparePart> findByContain(String keyword);

    SparePart findByName(String name);

    SparePart findByid(Integer id);
}
