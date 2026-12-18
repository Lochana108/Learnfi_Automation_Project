package dataProviders;

import org.testng.annotations.DataProvider;
import utilities.ExcelReaderUtility;

import java.io.IOException;

public class TestDataProvider {

    @DataProvider(name = "loginData")
    public static Object[][] loginData() throws IOException {
        return ExcelReaderUtility.readExcelData("credentials","login");
    }

    @DataProvider(name = "registerData")
    public static Object[][] registerData() throws IOException {
        return ExcelReaderUtility.readExcelData("credentials","register");
    }

    @DataProvider(name = "publicProfileData")
    public static Object[][] publicProfileData() throws IOException {
        return ExcelReaderUtility.readExcelData("credentials","profileForm");
    }
}
