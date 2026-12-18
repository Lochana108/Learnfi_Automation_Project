package testCases.Programs;

import base.BaseClass;
import base.LoginBaseClass;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProgramsPage;
import utilities.PropertyFileReader;

public class TC007_ProgramsTest extends LoginBaseClass {
    private static final Logger logger = LogManager.getLogger(TC007_ProgramsTest.class);

    @Test
    public void verifyFunctionalityOfProgramsByDirectSelection() {
        getDriver().get(PropertyFileReader.getInstance().getProperty("pagesurl", "ProgramsPage_URL"));

        ProgramsPage programsPage = new ProgramsPage(getDriver());
        programsPage.clickPopularSearches("Cloud");
        programsPage.setLevelFilter(1);
        programsPage.setRatingFilter(1);
        programsPage.setLanguageFilter(1);
        programsPage.clickSortBy("Rating");

        int index = 1;
        String selectSearchedPrograms = programsPage.getSelectSearchedProgramsText(index);

        if (!selectSearchedPrograms.equals("No programs available at the moment.")){
            logger.info("Search results found. Selecting program at index: {}", index);

            programsPage.selectSearchedPrograms(index);
            Assert.assertEquals(programsPage.getSelectedProgramHeading(),selectSearchedPrograms,"Program Text is incorrect");

            logger.info("Searched program heading verified successfully.");
        }else {
            logger.info("No programs available for the searched keyword.");

            Assert.assertEquals(selectSearchedPrograms, "No programs available at the moment.", "No Search Results message is incorrect");
        }
    }
}
