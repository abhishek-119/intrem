package org.example.FileReadAndWrite;

import java.io.IOException;

public class SetCellDataFunctions {

    public static void setPassResult(String path, String sheet, int row, int col, String result) throws IOException {
        ExcelUtils.setCellDatas(path, sheet, row, col, result);
        ExcelUtils.setCellDatas(path, sheet, row, col+1, "Pass");
        ExcelUtils.fillGreenColor(path, sheet, row, col+1);
    }


    public static void setFailResult(String path,String sheet,int row,int col,String result) throws IOException {
        ExcelUtils.setCellDatas(path, sheet, row, col, result);
        ExcelUtils.setCellDatas(path, sheet, row, col+1, "Fail");
        ExcelUtils.fillRedColor(path, sheet, row, col+1);
    }


    public static boolean  setResultNum(String path, String sheet, int row, int col, String col1, String col2) throws IOException {
        if(col2.isEmpty()){
            ExcelUtils.setCellDatas(path,sheet,row,col,col1);
            ExcelUtils.setCellDatas(path, sheet, row, col+1,"Empty");
            return true;
        }else{
            ExcelUtils.setCellDatas(path,sheet,row,col,col1);
            ExcelUtils.setCellDatas(path, sheet, row, col+1,col2);
        }
        int a= Integer.parseInt(col1);
        int b=Integer.parseInt(col2);
        System.out.println(a>b);
        return a < b;
    }

    public static void  setNumPagePass(String path, String sheet, int row, int col,String status) throws IOException {
        ExcelUtils.setCellDatas(path, sheet, row, col, status);
        ExcelUtils.fillGreenColor(path, sheet, row, col);
    }

    public static void setNumPageFail(String path, String sheet, int row, int col,String status) throws IOException {
        ExcelUtils.setCellDatas(path, sheet, row, col, status);
        ExcelUtils.fillRedColor(path, sheet, row, col);
    }


}
