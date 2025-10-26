package com.anoman.mechinerepair.model.machinecategory;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.poi.util.NotImplemented;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class MachineCategory {

    Integer id;

    String code;

    String name;

    String description;

}
