package com.anoman.mechinerepair.model.review;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@Builder
@NoArgsConstructor
public class UseOfPartRecap {

    String codePart;

    String parName;

    Double Qty;

    String unitName;
}
