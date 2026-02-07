package com.casestudy.pharma.vo;

import java.io.Serializable;
import java.util.Objects;

public class BatchVO implements Serializable {
     private String batchCode;
     private String medicineCode;
    private int weight;
    private double price;
    private String medicineType;
    private boolean refrigerationRequired;
    private double shippingCharge;
    private String careLevel;
    public String getBatchCode() {
        return batchCode;
    }

    public void setBatchCode(String batchCode) {
        this.batchCode = batchCode;
    }

    public String getMedicineCode() {
        return medicineCode;
    }

    public void setMedicineCode(String medicineCode) {
        this.medicineCode = medicineCode;
    }

    public int getWeight() {
        return weight;
    }

    public void setWeight(int weight) {
        this.weight = weight;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getMedicineType() {
        return medicineType;
    }

    public void setMedicineType(String medicineType) {
        this.medicineType = medicineType;
    }

    public boolean isRefrigerationRequired() {
        return refrigerationRequired;
    }

    public void setRefrigerationRequired(boolean refrigerationRequired) {
        this.refrigerationRequired = refrigerationRequired;
    }

    public double getShippingCharge() {
        return shippingCharge;
    }

    public void setShippingCharge(double shippingCharge) {
        this.shippingCharge = shippingCharge;
    }

    public String getCareLevel() {
        return careLevel;
    }

    public void setCareLevel(String careLevel) {
        this.careLevel = careLevel;
    }

    @Override
    public String toString() {
        return "BatchVO{" +
                "batchCode='" + batchCode + '\'' +
                ", medicineCode='" + medicineCode + '\'' +
                ", weight=" + weight +
                ", price=" + price +
                ", medicineType='" + medicineType + '\'' +
                ", refrigerationRequired=" + refrigerationRequired +
                ", shippingCharge=" + shippingCharge +
                ", careLevel='" + careLevel + '\'' +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        BatchVO batchVO = (BatchVO) o;
        return weight == batchVO.weight && Double.compare(price, batchVO.price) == 0 && refrigerationRequired == batchVO.refrigerationRequired && Double.compare(shippingCharge, batchVO.shippingCharge) == 0 && Objects.equals(batchCode, batchVO.batchCode) && Objects.equals(medicineCode, batchVO.medicineCode) && Objects.equals(medicineType, batchVO.medicineType) && Objects.equals(careLevel, batchVO.careLevel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(batchCode, medicineCode, weight, price, medicineType, refrigerationRequired, shippingCharge, careLevel);
    }
}
