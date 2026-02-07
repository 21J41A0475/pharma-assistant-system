package com.casestudy.pharma.dao;

import com.casestudy.pharma.exceptions.PharmaException;
import com.casestudy.pharma.vo.BatchVO;

public interface  BatchDAO {
    boolean isBatchCodeExists(String batchCode) throws PharmaException;
    boolean isMedicineCodeExists(String medCode) throws PharmaException;
    double getShippingCharge(String type, String weightRange) throws PharmaException;
    void addBatch(BatchVO batch) throws PharmaException;
}
