package com.anoman.mechinerepair.model.unit;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Unit {

    Integer id;

    String code;

    String unitName;

    String description;
}
