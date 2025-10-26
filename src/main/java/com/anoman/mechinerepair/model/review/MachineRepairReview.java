package com.anoman.mechinerepair.model.review;

import com.anoman.mechinerepair.model.machine.Machine;
import com.anoman.mechinerepair.model.machinecategory.MachineCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class MachineRepairReview {

    Machine machine;

    MachineCategory machineCategory;

    Integer repairCount;

}
