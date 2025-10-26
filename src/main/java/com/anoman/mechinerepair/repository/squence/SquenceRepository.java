package com.anoman.mechinerepair.repository.squence;


import com.anoman.mechinerepair.model.squence.SquenceRead;
import com.anoman.mechinerepair.model.squence.SquenceRegister;
import com.anoman.mechinerepair.model.squence.SquenceUpdate;

public interface SquenceRepository {

    void create(SquenceRegister register);

    void update(SquenceUpdate update);

    SquenceRead findbyEntityWithoutPeriode(String nameEntity);

    SquenceRead findByEntityWithPeriode(String nameEntity, Long periode);

}
