package com.anoman.mechinerepair.model.sparepart;

import com.anoman.mechinerepair.model.unit.Unit;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SparePart {

    Integer id;

    Unit unit;

    String partCode;

    String partName;

    String description;

}
