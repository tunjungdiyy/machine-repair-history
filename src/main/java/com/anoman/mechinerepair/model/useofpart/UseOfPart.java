package com.anoman.mechinerepair.model.useofpart;

import com.anoman.mechinerepair.model.machinerepair.MachineRepair;
import com.anoman.mechinerepair.model.sparepart.SparePart;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UseOfPart {

    Integer id;

    String code;

    MachineRepair machineRepair;

    SparePart sparePart;

    Double qty;

}
