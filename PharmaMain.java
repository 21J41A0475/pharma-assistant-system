package com.casestudy.pharma.main;

import com.casestudy.pharma.bo.BatchBO;
import com.casestudy.pharma.exceptions.PharmaBusinessException;
import com.casestudy.pharma.exceptions.PharmaException;
import com.casestudy.pharma.vo.BatchVO;

import java.util.Scanner;

public class PharmaMain {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BatchVO batchVO = new BatchVO();
        BatchBO batchBO = new BatchBO();
        try {
            System.out.print("Enter Batch Code (BTC-xxxx): ");
            batchVO.setBatchCode(sc.next());

            System.out.print("Enter Medicine Code: ");
            batchVO.setMedicineCode(sc.next());

            System.out.print("Enter Weight: ");
            batchVO.setWeight(sc.nextInt());

            System.out.print("Enter Price: ");
            batchVO.setPrice(sc.nextDouble());

            System.out.print("Enter Medicine Type (Capsule/Tablet/Syrup): ");
            batchVO.setMedicineType(sc.next());

            System.out.print("Refrigeration required (true/false): ");
            batchVO.setRefrigerationRequired(sc.nextBoolean());
            batchBO.processBatch(batchVO);
            System.out.println("Batch Successfully Added!");

        }  catch (PharmaBusinessException ex) {
            System.err.println("Business Error [" + ex.getErrorCode() + "]: " + ex.getMessage());
        } catch (PharmaException ex) {
            System.err.println("System Error: " + ex.getMessage());
        } catch (Exception ex) {
            System.err.println("Unexpected Error: " + ex.getMessage());
        }
    }
}
