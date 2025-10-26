package com.anoman.mechinerepair.repository.sparepart;

import com.anoman.mechinerepair.commons.SparePartTableName;
import com.anoman.mechinerepair.commons.UnitTableName;
import com.anoman.mechinerepair.config.DatabaseConfig;
import com.anoman.mechinerepair.model.sparepart.SparePart;
import com.anoman.mechinerepair.shared.SparePartBuilder;
import lombok.extern.slf4j.Slf4j;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class SparePartRepositoryImpl implements SparePartRepository{

    SparePartBuilder builder = new SparePartBuilder();
    SparePartTableName tableName = new SparePartTableName();
    UnitTableName unitTableName = new UnitTableName();

    String table = tableName.getTableName();
    String id = tableName.getId();
    String unitId = tableName.getUnitId();
    String code = tableName.getCode();
    String name = tableName.getName();
    String desc = tableName.getDescription();

    @Override
    public void create(SparePart part) {

        try {
            String query = "insert into " + table + " ( " + unitId + " , " + code + " , " + name + " , " + desc + " ) value ( ? , ? , ? , ? )";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, part.getUnit().getId());
            preparedStatement.setString(2, part.getPartCode());
            preparedStatement.setString(3, part.getPartName().toUpperCase());
            preparedStatement.setString(4, part.getDescription());

            preparedStatement.executeUpdate();

            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Create Sparepart : " + String.valueOf(e), getClass());
        }

    }

    @Override
    public void update(SparePart part) {
        try {
            String query = "update " + table + " set " + unitId + " = ? , " + name + " = ? , " + desc + " = ? where " + id + " = ?";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, part.getUnit().getId());
            preparedStatement.setString(2, part.getPartName().toUpperCase());
            preparedStatement.setString(3, part.getDescription());
            preparedStatement.setInt(4, part.getId());

            preparedStatement.executeUpdate();

            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed update spare part : " + String.valueOf(e), getClass());
        }
    }

    @Override
    public void delete(Integer idPart) {

        try {
            String query = "delete from " + table + " where " + id + " = ? ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, idPart);

            preparedStatement.executeUpdate();

            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed delete spare part : " + String.valueOf(e), getClass());
        }
    }

    @Override
    public List<SparePart> findAll() {
        /**
         * select * from spare_parts
         * join units on units.id = spare_parts.unit_id
         * order by spare_parts.part_name asc;
         */
        List<SparePart> sparePartList = new ArrayList<>();

        try {
            String query = "select * from " + table +
                    " join " + unitTableName.getTableName() + " on " +
                    unitTableName.getTableName() + "." + unitTableName.getIdColumn() + " = " +
                    table + "." + unitId + " order by " + table + "." + name + " asc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                sparePartList.add(builder.sparePart(resultSet));
            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            log.error("failed find all : " + String.valueOf(e), getClass());
        }

        return sparePartList;
    }

    @Override
    public List<SparePart> findByContain(String keyword) {
        /**
         * select * from spare_parts
         * join units on units.id = spare_parts.unit_id
         * order by spare_parts.part_name asc;
         */
        List<SparePart> sparePartList = new ArrayList<>();

        try {
            String query = "select * from " + table +
                    " join " + unitTableName.getTableName() + " on " +
                    unitTableName.getTableName() + "." + unitTableName.getIdColumn() + " = " +
                    table + "." + unitId +
                    " where " + table + "." + name + " like " + "'%" + keyword + "%'" +
                    " order by " + table + "." + name + " asc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                sparePartList.add(builder.sparePart(resultSet));
            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            log.error("failed find by name contain : " + String.valueOf(e), getClass());
        }

        return sparePartList;
    }

    @Override
    public SparePart findByName(String name) {
        /**
         * select * from spare_parts
         * join units on units.id = spare_parts.unit_id
         * order by spare_parts.part_name asc;
         */
        SparePart sparePart = new SparePart();

        try {
            String query = "select * from " + table +
                    " join " + unitTableName.getTableName() + " on " +
                    unitTableName.getTableName() + "." + unitTableName.getIdColumn() + " = " +
                    table + "." + unitId +
                    " where " + table + "." + this.name + " = ? ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, name);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                sparePart = builder.sparePart(resultSet);
            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            log.error("failed find by name : " + String.valueOf(e), getClass());
        }

        return sparePart;
    }

    @Override
    public SparePart findByid(Integer id) {
        /**
         * select * from spare_parts
         * join units on units.id = spare_parts.unit_id
         * order by spare_parts.part_name asc;
         */
        SparePart sparePart = new SparePart();

        try {
            String query = "select * from " + table +
                    " join " + unitTableName.getTableName() + " on " +
                    unitTableName.getTableName() + "." + unitTableName.getIdColumn() + " = " +
                    table + "." + unitId +
                    " where " + table + "." + this.id + " = ? ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, id);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                sparePart = builder.sparePart(resultSet);
            }

            resultSet.close();
            preparedStatement.close();

        } catch (SQLException e) {
            log.error("failed find by id : " + String.valueOf(e), getClass());
        }

        return sparePart;
    }
}
