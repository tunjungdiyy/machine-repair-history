package com.anoman.mechinerepair.model.review;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class DetailUseOfPart {

    String codeRepair;

    String machineNumber;

    Double qty;

    String unitName;

    String date;

    String team;

    String desc;
}
