package com.anoman.mechinerepair.service.useofpart;

import com.anoman.mechinerepair.model.useofpart.UseOfPart;

import java.util.List;

public interface UseOfPartService {

    Boolean register(Integer machineRepairId, Integer partId, Double qty);

    Boolean delete(Integer repairId);

    List<UseOfPart> findByDate(Long from, Long to);

    List<UseOfPart> findByPartAndDate(String partName, Long from, Long to);

    List<UseOfPart> findByPartContainAndDate(String keyword, Long from, Long to);

    List<UseOfPart> findByIdRepair(Integer id);

}
