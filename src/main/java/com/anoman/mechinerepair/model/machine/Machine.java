package com.anoman.mechinerepair.model.machine;

import com.anoman.mechinerepair.model.machinecategory.MachineCategory;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Machine {

    Integer id;

    MachineCategory machineCategory;

    String mechienCode;

    String machineNumber;

    String brand;

    String spec;

    String status;

}
