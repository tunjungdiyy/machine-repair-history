package com.anoman.mechinerepair.repository.useofpart;

import com.anoman.mechinerepair.model.useofpart.UseOfPart;

import java.util.List;

public interface UseOfPartRepository {

    void create(UseOfPart useOfPart);

    void delete(Integer idRepair);

    List<UseOfPart> findAll();

    List<UseOfPart> findByIdRepair(Integer idRepair);

    List<UseOfPart> findByDateRepair(Long from, Long to);

    List<UseOfPart> findByPartAndDate(String partName, Long from, Long to);

    List<UseOfPart> findByPartContainAndDate(String keyword, Long from, Long to);

}
