package utilities;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;


public class ExcelReaderUtility{

    public static Object[][] readExcelData(String xlFileName, String xlSheet) throws IOException {
        File excel = new File(System.getProperty("user.dir")+"\\testData\\"+xlFileName+".xlsx");

        try(FileInputStream file = new FileInputStream(excel);
            XSSFWorkbook workbook = new XSSFWorkbook(file)){

            XSSFSheet sheet = workbook.getSheet(xlSheet);
            int totalRows = sheet.getLastRowNum();
            int totalColumn = sheet.getRow(0).getLastCellNum();

            String[][] testData = new String[totalRows][totalColumn];

            DataFormatter formatter = new DataFormatter();

            for (int i = 1; i <= totalRows; i++) {
                for (int j = 0; j < totalColumn; j++) {
                    if(sheet.getRow(i) != null){
                        testData[i-1][j]= formatter.formatCellValue(sheet.getRow(i).getCell(j));
                    }else{
                        testData[i-1][j] = "";
                    }
                }
            }
            return testData;
        }
    }
}
