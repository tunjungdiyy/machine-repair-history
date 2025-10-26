package com.anoman.mechinerepair.model.squence;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class SquenceRegister {

    String entityName;

    String prefix;

    Integer lastNumber;

    Long periode;

    String description;

}
