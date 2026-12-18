package testCases.login;

import base.BaseClass;
import dataProviders.TestDataProvider;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utilities.PropertyFileReader;

public class TC003_LoginTest extends BaseClass {
    private static final Logger logger = LogManager.getLogger(TC003_LoginTest.class);

    @Test
    public void verifyLoginPageUIelements() {
        logger.info("--------Starting TC002_LoginTest--------");
        HomePage homePage = new HomePage(getDriver());
        Assert.assertTrue(homePage.visibilityOfLogin(),"Log in Element is not displayed");
        homePage.logIn();

        logger.info("Verifying login Menu");
        LoginPage loginPage = new LoginPage(getDriver());
        String currenturl = getActionDriver().getCurrentURL();
        String expectedUrl = PropertyFileReader.getInstance().getProperty("pagesurl","LoginPage_URL");
        Assert.assertEquals(currenturl,expectedUrl,"Navigation to Login Page failed!");

        logger.info("Verifying Email field");
        Assert.assertTrue(loginPage.isEmailFieldDisplayed(), "Email field is not displayed");

        logger.info("Verifying Password field");
        Assert.assertTrue(loginPage.isPasswordFieldDisplayed(), "Password field is not displayed");

        logger.info("Verifying Continue button");
        Assert.assertTrue(loginPage.isContinueButtonDisplayed(), "Continue button is not displayed");

    }

    @Test(dataProvider = "loginData",dataProviderClass = TestDataProvider.class)
    public void verifyLoginPageURL(String email,String password,String validation){
        getDriver().get(PropertyFileReader.getInstance().getProperty("pagesurl","LoginPage_URL"));
        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterEmail(email);
        loginPage.enterPassword(password);
        loginPage.clickContinueBtn();

        String navigationExpUrl = PropertyFileReader.getInstance().getProperty("pagesurl","HomePage_URL");
        boolean urlVerification = getActionDriver().waitForURL(navigationExpUrl);

        if(validation.equals("valid")){
            Assert.assertTrue(urlVerification,"Expecting login success but not navigated to dashboard!");
            logger.info("LOGIN SUCCESS | Valid credentials (email : "+email+" & password : "+password+" ) accepted. User successfully navigated to the dashboard.");
        }else{
            Assert.assertFalse(urlVerification,"Expecting login failed but navigated to dashboard!");
            logger.info("LOGIN FAILED | Invalid credentials(email : "+email+" & password : "+password+" ). Dashboard navigation was not successful as expected.");
        }
    }
}
