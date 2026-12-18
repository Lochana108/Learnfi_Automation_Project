package testCases.Programs;

import base.BaseClass;
import base.LoginBaseClass;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.ProgramsPage;
import utilities.PropertyFileReader;

import java.io.File;

public class TC006_ProgramSearchTest extends LoginBaseClass {
    private static final Logger logger = LogManager.getLogger(TC006_ProgramSearchTest.class);

    @Test
    public void verifyFunctionalityOfProgramsBySearchingWithClickingAllFilters(){
        HomePage homePage = new HomePage(getDriver());
        homePage.clickProgramsTab();

        String programsUrl = PropertyFileReader.getInstance().getProperty("pagesurl","ProgramsPage_URL");
        Assert.assertTrue(getActionDriver().waitForURL(programsUrl), "User is not navigated to Programs page");

        ProgramsPage programsPage = new ProgramsPage(getDriver());
        Assert.assertTrue(programsPage.isPageHeadingDisplayed(),"Explore Programs heading is not displayed..");
        Assert.assertEquals(programsPage.getPageHeading(),"Explore Programs","Page heading text is incorrect");
        logger.info("Explore Programs heading verified successfully");

        Assert.assertTrue(programsPage.isSearchFieldDisplayed(), "Search field is not displayed");
        logger.info("Search field verified");

        programsPage.searchProgram("DevOps");
        programsPage.clickAllFilters();
        programsPage.selectRatingsInAllFilters(1);
        //programsPage.selectCategory("Science and Mathematics");
        programsPage.selectPrice("Paid",1000,100000);
        programsPage.selectProgramType("All");
        programsPage.selectLearningMethod("Self Paced");
        programsPage.selectLanguageInAllFilters("Sinhala");
        programsPage.selectLevelInAllFilter("All Levels");
        programsPage.setVideoDuration(1,1000);
        programsPage.showResult();
        programsPage.clickSortBy("Rating");
        getActionDriver().waitForPageLoad();

        int index = 1;
        String SearchedPrograms = programsPage.getSelectSearchedProgramsText(index);

        if (!SearchedPrograms.equals("No programs available at the moment.")){
            logger.info("Search results found. Selecting program at index: {}", index);

            programsPage.selectSearchedPrograms(index);
            String selectedProgram = programsPage.getSelectedProgramHeading();
            Assert.assertEquals(selectedProgram,SearchedPrograms,"Program Text is incorrect");
            logger.info("Searched program heading verified successfully.");

            File downloadedFile = programsPage.downloadFile();

            Assert.assertNotNull(downloadedFile, "PDF file was not downloaded successfully");

            logger.info("PDF downloaded successfully: {}", downloadedFile.getName());
        }else {
            logger.info("No programs available for the searched keyword.");
            Assert.assertEquals(SearchedPrograms, "No programs available at the moment.", "No Search Results message is incorrect");
        }
    }
}
