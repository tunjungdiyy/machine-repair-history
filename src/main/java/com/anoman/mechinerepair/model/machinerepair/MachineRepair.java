package com.anoman.mechinerepair.model.machinerepair;

import com.anoman.mechinerepair.model.machine.Machine;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MachineRepair {

    Integer id;

    Machine machine;

    String code;

    Long stardate;

    Long endDate;

    String team;

    String description;

}
