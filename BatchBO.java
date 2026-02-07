package com.casestudy.pharma.bo;

import com.casestudy.pharma.dao.BatchDAO;
import com.casestudy.pharma.dao.BatchDAOImpl;
import com.casestudy.pharma.exceptions.PharmaBusinessException;
import com.casestudy.pharma.exceptions.PharmaException;
import com.casestudy.pharma.vo.BatchVO;

public class BatchBO {
    private final BatchDAO dao = new BatchDAOImpl();

    public void processBatch(BatchVO batch) throws PharmaException, PharmaBusinessException {
        if (!batch.getBatchCode().matches("BTC-\\d{4}"))
            throw new PharmaBusinessException("Invalid batch code format", 513);
        if (dao.isBatchCodeExists(batch.getBatchCode()))
            throw new PharmaBusinessException("Batch code already exists", 511);

        if (!dao.isMedicineCodeExists(batch.getMedicineCode()))
            throw new PharmaBusinessException("Medicine code does not exist", 510);

        if (batch.getWeight() < 100)
            throw new PharmaBusinessException("Weight must be ≥ 100", 512);
        String weightRange = (batch.getWeight() <= 500) ? "W1" :
                (batch.getWeight() <= 1000) ? "W2" : "W3";
        double charge = dao.getShippingCharge(batch.getMedicineType(), weightRange);
        if (batch.isRefrigerationRequired()) {
            charge += charge * 0.05;
        }
        batch.setShippingCharge(charge);
        String careLevel = switch (batch.getMedicineType().toLowerCase()) {
            case "capsule" -> "Normal";
            case "tablet" -> "High";
            case "syrup" -> "Extremely High";
            default -> "Unknown";
        };
        batch.setCareLevel(careLevel);
        dao.addBatch(batch);
    }
}
