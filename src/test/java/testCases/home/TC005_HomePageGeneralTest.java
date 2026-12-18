package testCases.home;

import base.BaseClass;
import base.LoginBaseClass;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import utilities.PropertyFileReader;

public class TC005_HomePageGeneralTest extends LoginBaseClass {

    private static final Logger logger = LogManager.getLogger(TC005_HomePageGeneralTest.class);

    @Test
    public void verifyHomePageElementsVisibility(){
        HomePage homePage = new HomePage(getDriver());
        logger.info("verifying visibility of learnfi logo");
        Assert.assertTrue(homePage.visibilityOfLearnfiLogo(),"Learnfi Logo is not displayed..");

        logger.info("verifying visibility of program button");
        Assert.assertTrue(homePage.visibilityOfProgramBtn(),"Programs Element is not displayed");

        logger.info("verifying visibility of Notification button");
        Assert.assertTrue(homePage.visibilityOfNotificationBtn(),"Notification button is not displayed..");

        logger.info("verifying visibility of Who we are button");
        Assert.assertTrue(homePage.visibilityOfWhoWeAreBtn(),"'Who we are' button is not displayed..");

        logger.info("verifying visibility of Main Heading");
        Assert.assertTrue(homePage.visibilityOfMainHeading(),"'Main Heading is not displayed..");

        logger.info("verifying visibility of Serach Field");
        Assert.assertTrue(homePage.visibilityOfProgramSearchField(),"Search Field is not displayed..");

        logger.info("verifying visibility of Search Button");
        Assert.assertTrue(homePage.visibilityOfSearchButton(),"Search button is not displayed..");

    }

    @Test
    public void verifyFunctionalityOfWhoWeAreBtn(){
        HomePage homePage = new HomePage(getDriver());
        homePage.clickProgramsTab();

        String programsUrl = PropertyFileReader.getInstance().getProperty("pagesurl","ProgramsPage_URL");
        Assert.assertTrue(getActionDriver().waitForURL(programsUrl),
                "User is not navigated to Programs page");
    }
}
