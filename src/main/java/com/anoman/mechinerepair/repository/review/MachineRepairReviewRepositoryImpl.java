package com.anoman.mechinerepair.repository.review;

import com.anoman.mechinerepair.shared.MachineRepairReviewBuilder;
import com.anoman.mechinerepair.config.DatabaseConfig;
import com.anoman.mechinerepair.model.review.MachineRepairReview;
import lombok.extern.slf4j.Slf4j;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class MachineRepairReviewRepositoryImpl implements MachineRepairReviewRepository{

    @Override
    public List<MachineRepairReview> reviewMesin(Long from, Long to) {

        /**
         * select
         * m.*,
         * mc.*,
         * count(mr.machine_id) as machine_repair
         * from machine m
         * join machine_category mc on mc.id = m.category_id
         * left join machine_repair mr on mr.machine_id = m.id
         * group by m.id order by m.machine_number;
         */

        List<MachineRepairReview> machineRepairReviewList = new ArrayList<>();
        MachineRepairReviewBuilder machineRepairReviewBuilder = new MachineRepairReviewBuilder();

        try {
            String query = "select m.*, mc.*, " +
                    "count(mr.machine_id) as repair " +
                    "from machine m " +
                    "join machine_category mc on mc.id = m.category_id " +
                    "left join machine_repair mr on mr.machine_id = m.id " +
                    "where mr.end_date between ? and ? " +
                    "group by m.id, mc.id order by repair desc";

            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setLong(1, from);
            preparedStatement.setLong(2, to);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineRepairReviewList.add(machineRepairReviewBuilder.machineRepairReview(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed create machine reapir review : " + String.valueOf(e), getClass());
        }

        return machineRepairReviewList;

    }

    @Override
    public List<MachineRepairReview> findbyStatus(String status, Long from, Long to) {
        /**
         * select
         * m.*,
         * mc.*,
         * count(mr.machine_id) as machine_repair
         * from machine m
         * join machine_category mc on mc.id = m.category_id
         * left join machine_repair mr on mr.machine_id = m.id
         * where m.category_id = 6 and m.status = 'ACTIVE'
         * group by m.id order by m.machine_number;
         */
        List<MachineRepairReview> machineRepairReviewList = new ArrayList<>();
        MachineRepairReviewBuilder machineRepairReviewBuilder = new MachineRepairReviewBuilder();

        try {
            String query = "select m.*, mc.*, " +
                    "count(mr.machine_id) as repair " +
                    "from machine m " +
                    "join machine_category mc on mc.id = m.category_id " +
                    "left join machine_repair mr on mr.machine_id = m.id " +
                    "where m.status = ? and " +
                    "mr.end_date between ? and ? " +
                    "group by m.id, mc.id order by repair desc";

            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, status.toUpperCase());
            preparedStatement.setLong(2, from);
            preparedStatement.setLong(3, to);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineRepairReviewList.add(machineRepairReviewBuilder.machineRepairReview(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed create machine reapir review find by status : " + String.valueOf(e), getClass());
        }

        return machineRepairReviewList;
    }

    @Override
    public List<MachineRepairReview> findByCategoryMachine(String categoryName, Long from, Long to) {
        /**
         * select
         * m.*,
         * mc.*,
         * count(mr.machine_id) as machine_repair
         * from machine m
         * join machine_category mc on mc.id = m.category_id
         * left join machine_repair mr on mr.machine_id = m.id
         * where m.category_id = 6 and m.status = 'ACTIVE'
         * group by m.id order by m.machine_number;
         */
        List<MachineRepairReview> machineRepairReviewList = new ArrayList<>();
        MachineRepairReviewBuilder machineRepairReviewBuilder = new MachineRepairReviewBuilder();

        try {
            String query = "select m.*, mc.*, " +
                    "count(mr.machine_id) as repair " +
                    "from machine m " +
                    "join machine_category mc on mc.id = m.category_id " +
                    "left join machine_repair mr on mr.machine_id = m.id " +
                    "where mc.category_name = ? and " +
                    "mr.end_date between ? and ? " +
                    "group by m.id, mc.id order by repair desc";

            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, categoryName.toUpperCase());
            preparedStatement.setLong(2, from);
            preparedStatement.setLong(3, to);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineRepairReviewList.add(machineRepairReviewBuilder.machineRepairReview(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed create machine reapir review find by category mesin : " + String.valueOf(e), getClass());
        }

        return machineRepairReviewList;
    }

    @Override
    public List<MachineRepairReview> findByCategoryAndStatus(String status, String categoryName, Long from, Long to) {
        /**
         * select
         * m.*,
         * mc.*,
         * count(mr.machine_id) as machine_repair
         * from machine m
         * join machine_category mc on mc.id = m.category_id
         * left join machine_repair mr on mr.machine_id = m.id
         * where m.category_id = 6 and m.status = 'ACTIVE'
         * group by m.id order by m.machine_number;
         */
        List<MachineRepairReview> machineRepairReviewList = new ArrayList<>();
        MachineRepairReviewBuilder machineRepairReviewBuilder = new MachineRepairReviewBuilder();

        try {
            String query = "select m.*, mc.*, " +
                    "count(mr.machine_id) as repair " +
                    "from machine m " +
                    "join machine_category mc on mc.id = m.category_id " +
                    "left join machine_repair mr on mr.machine_id = m.id " +
                    "where mc.category_name = ? and m.status = ? and " +
                    "mr.end_date between ? and ? " +
                    "group by m.id, mc.id order by repair desc";

            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, categoryName.toUpperCase());
            preparedStatement.setString(2, status.toUpperCase());
            preparedStatement.setLong(3, from);
            preparedStatement.setLong(4, to);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                machineRepairReviewList.add(machineRepairReviewBuilder.machineRepairReview(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed create machine reapir review find by category and status : " + String.valueOf(e), getClass());
        }

        return machineRepairReviewList;
    }
}
