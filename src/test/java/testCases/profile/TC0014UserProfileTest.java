package testCases.profile;

import base.LoginBaseClass;
import dataProviders.TestDataProvider;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.userProfile.PublicProfilePage;
import pages.userProfile.UserProfile;
import utilities.PropertyFileReader;

import java.util.List;

public class TC0014UserProfileTest extends LoginBaseClass {
    private static final Logger logger = LogManager.getLogger(TC0014UserProfileTest.class);

    @Test
    public void verifyFunctionalityWithQUICKACTIONofProfile() {
        UserProfile userProfile = new UserProfile(getDriver());

        userProfile.clickProfileIcon();
        String actualTextMPC = userProfile.clickMyPromoCode().trim();
        Assert.assertEquals(actualTextMPC, "My Promo Code", "My Promo Code heading is not displayed as expected");
        logger.info("Successfully verified My Promo Code heading");

        getDriver().navigate().back();
        getActionDriver().waitForPageLoad();
        logger.info("Successfully navigated back to the previous page");

        userProfile.clickProfileIcon();
        String actualTextMC = userProfile.clickMyCourse().trim();
        Assert.assertEquals(actualTextMC, "My Courses", "My Course heading is not displayed as expected");
        logger.info("Successfully verified My Course heading");

        getDriver().navigate().back();
        getActionDriver().waitForPageLoad();
        logger.info("Successfully navigated back to the previous page");

        userProfile.clickProfileIcon();
        String actualTextPH = userProfile.clickPaymentHistory().trim();
        Assert.assertEquals(actualTextPH, "Payment History", "Payment history heading is not displayed as expected");
        logger.info("Successfully verified Payment history heading.");

        getDriver().navigate().back();
        getActionDriver().waitForPageLoad();
        logger.info("Successfully navigated back to the previous page");

        userProfile.clickProfileIcon();
        userProfile.clickProfile();

        String expectedUrl = PropertyFileReader.getInstance().getProperty("pagesurl", "StudentProfilePage_URL");
        String actualUrl = getActionDriver().getCurrentURL();
        Assert.assertEquals(actualUrl, expectedUrl, "User is not navigated to the expected URL.");
        logger.info("Successfully verified the expected URL : {}", expectedUrl);
    }

    @Test(dataProvider = "publicProfileData", dataProviderClass = TestDataProvider.class)
    public void verifyFunctionalityOfPublicProfile(String firstName, String lastName, String userName, String heading, String biography, String language, String dob, String gender, String mobileNumCountry, String mobileNumber, String school, String university, String testType) {

        getDriver().get(PropertyFileReader.getInstance().getProperty("pagesurl", "StudentProfilePage_URL"));

        PublicProfilePage publicProfilePage = new PublicProfilePage(getDriver());
        publicProfilePage.selectProfileTab();
        publicProfilePage.updateForm(firstName, lastName, userName, heading, biography, language, dob, gender, mobileNumCountry, mobileNumber, school, university);

        List<String> expectedErrors = publicProfilePage.getExpectedErrors(firstName, lastName, userName, dob, school);

        if (testType.equalsIgnoreCase("valid")) {
            Assert.assertTrue(expectedErrors.isEmpty(), "Valid test data must not contain empty fields");
            publicProfilePage.clickSave();

            Assert.assertTrue(publicProfilePage.isProfilePopupDisplayed(), "Popup is not displayed");

            String actualPopupText = publicProfilePage.getProfileSuccessPopupText();
            Assert.assertTrue(actualPopupText.contains("Success !"), "Popup does not contain expected text");

            logger.info("Successfully verified Profile success.");
            publicProfilePage.clickOkbtn();

        } else {
            Assert.assertFalse(expectedErrors.isEmpty(), "Invalid test data must contain at least one empty field");

            List<String> actualErrors = publicProfilePage.getDisplayedErrors();
            Assert.assertEquals(actualErrors, expectedErrors, "Error messages are incorrect");
            publicProfilePage.clickSave();

            Assert.assertTrue(publicProfilePage.isProfilePopupDisplayed(), "Popup is not displayed");

            String actualPopupText = publicProfilePage.getProfileUpdateFailedPopupText();
            Assert.assertTrue(actualPopupText.contains("Profile Update Failed"), "Popup does not contain expected text");

            logger.info("Successfully verified Profile Update Failed.");
            publicProfilePage.clickOkbtn();
        }
    }

    @Test
    public void uploadAndRemoveImageInProfile() {
        getDriver().get(PropertyFileReader.getInstance().getProperty("pagesurl", "StudentProfilePage_URL"));

        PublicProfilePage publicProfilePage = new PublicProfilePage(getDriver());
        publicProfilePage.selectPhotoTab();

        String imagePath = "C:\\Users\\malsh\\Downloads\\uploadImage\\uploadImageJPG.jpg";
        String uploadPopupMessage = publicProfilePage.uploadProfilePhoto(imagePath);

        Assert.assertTrue(uploadPopupMessage.equals("Success !") || uploadPopupMessage.equals("Profile Update Failed"), "Expected profile photo upload popup was not displayed.");
        logger.info("Expected profile photo upload popup was displayed.");

        if (uploadPopupMessage.equals("Success !")){
            logger.info("Success popup message verified.");

            String actualSrc = publicProfilePage.getProfilePictureSrc();
            Assert.assertTrue(actualSrc.contains("/learnfi/student/profile-image/"),"Profile picture was not uploaded successfully.");

            logger.info("Profile picture uploaded and verified successfully.");

        }else if (uploadPopupMessage.equals("Profile Update Failed")) {

            Assert.fail("Profile photo upload failed.");

        } else {
            Assert.fail("Unexpected message received: " + uploadPopupMessage);
        }

        String removePopupMessage = publicProfilePage.removeProfileImage();

        Assert.assertTrue(removePopupMessage.equals("Success !") || removePopupMessage.equals("Profile Update Failed"), "Expected profile photo upload popup was not displayed.");
        logger.info("Expected profile photo remove popup was displayed.");

        if (removePopupMessage.equals("Success !")){
            logger.info("Success popup message verified.");

            String actualSrc = publicProfilePage.getProfilePictureSrc();
            Assert.assertTrue(actualSrc.contains("/assets/avatar-placeholder"),"Profile picture was not removed successfully.");

            logger.info("Profile picture removed successfully.");

        }else if (removePopupMessage.equals("Profile Update Failed")) {

            Assert.fail("Profile photo remove failed.");

        } else {
            Assert.fail("Unexpected message received: " + removePopupMessage);
        }
    }

    @Test
    public void logoutAccount(){
        UserProfile userProfile = new UserProfile(getDriver());
        userProfile.clickProfileIcon();
        userProfile.clickLogout();

        Assert.assertTrue(userProfile.isLogoutConfirmationDisplayed(),"Logout confirmation popup is not displayed.");
        logger.info("Logout confirmation popup is displayed after clicking logout.");

        userProfile.staySignedIn();
        logger.info("Stay Signed in clicked.!");

        Assert.assertTrue(userProfile.isProfileIconDisplayed(),"Profile icon is not displayed after clicking Stay signed in.");
        logger.info("Profile icon is displayed after clicking Stay signed in.");

        userProfile.clickProfileIcon();
        userProfile.clickLogout();

        Assert.assertTrue(userProfile.isLogoutConfirmationDisplayed(),"Logout confirmation popup is not displayed.");
        logger.info("Logout confirmation popup is displayed after clicking logout.");

        userProfile.confirmLogout();
        logger.info("Yes, Logout clicked successfully.!");

        Assert.assertFalse(userProfile.isProfileIconDisplayed(),"Profile icon is still displayed after logout.");
        logger.info("Profile icon is not displayed after successfull logout.");
    }
}
