package base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import pages.LoginPage;
import utilities.PropertyFileReader;

public class LoginBaseClass extends BaseClass{
    private static final Logger logger = LogManager.getLogger(LoginBaseClass.class);

    @BeforeMethod
    public void loginBeforeTest(){
        getDriver().get(PropertyFileReader.getInstance().getProperty("pagesurl", "LoginPage_URL"));

        LoginPage loginPage = new LoginPage(getDriver());
        loginPage.enterEmail(PropertyFileReader.getInstance().getProperty("credentials", "email"));
        loginPage.enterPassword(PropertyFileReader.getInstance().getProperty("credentials", "password"));
        loginPage.clickContinueBtn();
        loginPage.clickCloseBtn();

        String navigationExpUrl = PropertyFileReader.getInstance().getProperty("pagesurl","HomePage_URL");
        boolean urlVerification = getActionDriver().waitForURL(navigationExpUrl);

        Assert.assertTrue(urlVerification, "Login precondition failed! User was not navigated to the dashboard.");
        logger.info("LOGIN SUCCESS | User successfully logged in. Dashboard navigation verified.");
    }

}
