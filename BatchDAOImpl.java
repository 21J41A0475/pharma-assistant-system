package com.casestudy.pharma.dao;

import com.casestudy.pharma.exceptions.PharmaException;
import com.casestudy.pharma.util.DBUtil;
import com.casestudy.pharma.vo.BatchVO;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class BatchDAOImpl implements BatchDAO {
    @Override
    public boolean isBatchCodeExists(String batchCode) throws PharmaException{
        try(Connection con= DBUtil.getConnection()){
            PreparedStatement preparedStatement=con.prepareStatement("SELECT 1 FROM batch_info where batch_code=?");
          preparedStatement.setString(1,batchCode);
            ResultSet resultSet=preparedStatement.executeQuery();
            return resultSet.next();
        }
         catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @Override
    public boolean isMedicineCodeExists(String medCode) throws PharmaException {
        try (Connection con = DBUtil.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT 1 FROM medicine_master WHERE medicine_code=?");
            ps.setString(1, medCode);
            ResultSet rs = ps.executeQuery();
            return rs.next();
        } catch (Exception e) {
            throw new PharmaException("DB error checking medicine code", e);
        }
    }

    @Override
    public double getShippingCharge(String type, String weightRange) throws PharmaException {
        try (Connection con = DBUtil.getConnection()) {
            PreparedStatement ps = con.prepareStatement("SELECT shipping_charge FROM shipping_master WHERE medicine_type=? AND weight_range=?");
            ps.setString(1, type);
            ps.setString(2, weightRange);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return rs.getDouble(1);
            throw new PharmaException("Shipping charge not found for " + type + " and " + weightRange);
        } catch (Exception e) {
            throw new PharmaException("DB error fetching shipping charge", e);
        }
    }

    @Override
    public void addBatch(BatchVO batch) throws PharmaException {
        try (Connection con = DBUtil.getConnection()) {
            PreparedStatement ps = con.prepareStatement("INSERT INTO batch_info VALUES (?, ?, ?, ?, ?, ?, ?, ?)");
            ps.setString(1, batch.getBatchCode());
            ps.setString(2, batch.getMedicineCode());
            ps.setInt(3, batch.getWeight());
            ps.setDouble(4, batch.getPrice());
            ps.setString(5, batch.getMedicineType());
            ps.setBoolean(6, batch.isRefrigerationRequired());
            ps.setDouble(7, batch.getShippingCharge());
            ps.setString(8, batch.getCareLevel());
            ps.executeUpdate();
        } catch (Exception e) {
            throw new PharmaException("Error inserting batch", e);
        }
    }
}

