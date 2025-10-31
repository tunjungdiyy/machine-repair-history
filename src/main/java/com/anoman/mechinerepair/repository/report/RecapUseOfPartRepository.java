package com.anoman.mechinerepair.repository.report;

import com.anoman.mechinerepair.model.review.DetailMachinRepair;
import com.anoman.mechinerepair.model.review.DetailUseOfPart;
import com.anoman.mechinerepair.model.review.UseOfPartRecap;

import java.util.List;

public interface RecapUseOfPartRepository {

    List<UseOfPartRecap> findAll(Long from, Long to);

    List<DetailUseOfPart> findAllDetailUsePart(String partName, Long start, Long end);

    List<DetailMachinRepair> findAllDetailMachineUsePart(Integer id, Long start, Long end);

}
