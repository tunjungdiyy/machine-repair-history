package com.anoman.mechinerepair.model.review;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetailMachinRepair {
    String codeRepair;

    String part;

    Double qty;

    String unitName;

    String date;

    String team;

    String desc;
}
