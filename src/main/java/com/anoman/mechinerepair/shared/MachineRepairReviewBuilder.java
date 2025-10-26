package com.anoman.mechinerepair.shared;

import com.anoman.mechinerepair.model.review.MachineRepairReview;
import lombok.extern.slf4j.Slf4j;

import java.sql.ResultSet;
import java.sql.SQLException;

@Slf4j
public class MachineRepairReviewBuilder {

    MachineBuilder machineBuilder = new MachineBuilder();
    MachineCategoryBuilder machineCategoryBuilder = new MachineCategoryBuilder();

    public MachineRepairReview machineRepairReview(ResultSet resultSet) {

        MachineRepairReview machineRepairReview = new MachineRepairReview();

        try {
            machineRepairReview.setMachineCategory(machineCategoryBuilder.machineCategoryAlias(resultSet));
            machineRepairReview.setMachine(machineBuilder.machineAlias(resultSet));
            machineRepairReview.setRepairCount(resultSet.getInt("repair"));
        } catch (SQLException e) {
            log.error("failed build machine repair", getClass());
        }

        return machineRepairReview;

    }

}
