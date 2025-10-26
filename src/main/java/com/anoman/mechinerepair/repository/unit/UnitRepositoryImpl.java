package com.anoman.mechinerepair.repository.unit;

import com.anoman.mechinerepair.commons.UnitTableName;
import com.anoman.mechinerepair.config.DatabaseConfig;
import com.anoman.mechinerepair.model.unit.Unit;
import com.anoman.mechinerepair.shared.UnitsBuilder;
import lombok.extern.slf4j.Slf4j;

import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

@Slf4j
public class UnitRepositoryImpl implements UnitRepository{

    UnitsBuilder builder = new UnitsBuilder();
    UnitTableName tableName = new UnitTableName();

    String table = tableName.getTableName();
    String id = tableName.getIdColumn();
    String code = tableName.getCode();
    String name = tableName.getUnitName();
    String desc = tableName.getDesc();

    @Override
    public void create(Unit unit) {

        try {
            String query = "insert into " + table + " ( " + code + " , " + name + " , " + desc + " ) value ( ? , ? , ? )";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, unit.getCode());
            preparedStatement.setString(2, unit.getUnitName().toUpperCase());
            preparedStatement.setString(3, unit.getDescription());

            preparedStatement.executeUpdate();

            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Create Unit : " + String.valueOf(e), getClass());
        }

    }

    @Override
    public void update(Unit unit) {

        try {
            String query = "update " + table + " set " + name + " = ? , " + desc + " = ? where " + id + " = ? ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, unit.getUnitName().toUpperCase());
            preparedStatement.setString(2, unit.getDescription());
            preparedStatement.setInt(3, unit.getId());

            preparedStatement.executeUpdate();

            preparedStatement.close();
        } catch (SQLException e) {
            log.error("failed update unit : " + String.valueOf(e), getClass());
        }
    }

    @Override
    public void delete(Integer id) {
        try {
            String query = "delete from " + table + " where " + this.id + " = ? ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, id);

            preparedStatement.executeUpdate();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Delete unit : " + String.valueOf(e), getClass());
        }
    }

    @Override
    public List<Unit> findAll() {
        List<Unit> unitList = new ArrayList<>();

        try {
            String query = "select * from " + table + " order by " + name + " asc ";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                unitList.add(builder.unit(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Find All : " + String.valueOf(e), getClass());
        }

        return unitList;
    }

    @Override
    public Unit findByName(String name) {
        Unit unit = new Unit();
        try {
            String query = "select * from " + table + " where " + this.name + " = ? order by " + this.name + " asc";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setString(1, name.toUpperCase());

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                unit = builder.unit(resultSet);
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Find By Name : " + String.valueOf(e), getClass());
        }

        return unit;
    }

    @Override
    public List<Unit> findByNameContain(String keyword) {
        List<Unit> unitList = new ArrayList<>();

        try {
            String query = "select * from " + table + " where " + name + " like " + "'%" + keyword.toUpperCase() + "%'" + " order by " + name + " asc";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                unitList.add(builder.unit(resultSet));
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Find by Contain : " + String.valueOf(e), getClass());
        }

        return unitList;
    }

    @Override
    public Unit findById(Integer id) {
        Unit unit = new Unit();
        try {
            String query = "select * from " + table + " where " + this.id + " = ?";
            PreparedStatement preparedStatement = DatabaseConfig.getConnection().prepareStatement(query);
            preparedStatement.setInt(1, id);

            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                unit = builder.unit(resultSet);
            }

            resultSet.close();
            preparedStatement.close();
        } catch (SQLException e) {
            log.error("Failed Find By id : " + String.valueOf(e), getClass());
        }

        return unit;
    }
}
