package testCases.registration;

import base.BaseClass;
import dataProviders.TestDataProvider;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import pages.RegisterPage;
import utilities.PropertyFileReader;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class TC001_RegisterUserTest extends BaseClass {

    private static final Logger logger = LogManager.getLogger(TC001_RegisterUserTest.class);

    @Test
    public void verifyRegistrationPageUIElements() {
        logger.info("--------Starting TC001_RegisterUserTest--------");
        HomePage home = new HomePage(getDriver());
        Assert.assertTrue(home.visibilityOfSignUp(), "Sign up Element is not displayed");
        home.signUp();

        logger.info("Verifying Register Menu");
        RegisterPage registerPage = new RegisterPage(getDriver());
        String expectedUrl = PropertyFileReader.getInstance().getProperty("pagesurl","RegisterPage_URL");
        String currentUrl = getActionDriver().getCurrentURL();
        Assert.assertEquals(currentUrl,expectedUrl,"Navigation to Register Page failed!");

        logger.info("Verifying continue With Google Button");
        Assert.assertTrue(registerPage.isContinueWithGoogleDisplayed(), "Continue with Google button is not displayed");

        logger.info("Verifying continue With Email button");
        Assert.assertTrue(registerPage.isContinueWithEmailDisplayed(), "Continue with Email button is not displayed");

        logger.info("Verifying go to Home button");
        Assert.assertTrue(registerPage.isGoToHomeDisplayed(), "Go to Home button is not displayed");

        logger.info("Verifying sign in button");
        Assert.assertTrue(registerPage.isSignInDisplayed(), "Sign in button is not displayed");

    }
    @Test(dataProvider = "registerData",dataProviderClass = TestDataProvider.class)
    public void verifyContinueWithEmailFunctionality(String firstName, String lastName, String email, String password, String confirmPassword, String testType){
        getDriver().get(PropertyFileReader.getInstance().getProperty("pagesurl","RegisterPage_URL"));
        RegisterPage registerPage = new RegisterPage(getDriver());
        registerPage.toGetRegisterForm();

        logger.info("verify the presence of First name field");
        Assert.assertTrue(registerPage.isFirstNameFieldDisplayed(),"First name field is not displayed");

        logger.info("verify the presence of Last name field");
        Assert.assertTrue(registerPage.isLastNameFieldDisplayed(),"Last name field is not displayed");

        logger.info("verify the presence of Email field");
        Assert.assertTrue(registerPage.isEmailFieldDisplayed(),"Email field is not displayed");

        logger.info("verify the presence of Password field");
        Assert.assertTrue(registerPage.isPasswordInputFieldDisplayed(),"Password field is not displayed");

        logger.info("verify the presence of Confirm Password field");
        Assert.assertTrue(registerPage.isConfirmPasswordInputFieldDisplayed(),"Confirm Password field is not displayed");

        logger.info("verify the presence of Checkbox");
        Assert.assertTrue(registerPage.isCheckBoxdDisplayed(),"Checkbox is not displayed");

        logger.info("verify the presence of SIGN UP WITH EMAIL button");
        Assert.assertTrue(registerPage.isSignUpWithEmailBtnDisplayed(),"SIGN UP WITH EMAIL button is not displayed");

        registerPage.fillRegistrationFormAndSubmit(firstName,lastName,email,password,confirmPassword);

        List<String> expectedErrors = registerPage.getExpectedErrors(firstName,lastName,email,password,confirmPassword);

        if(testType.equalsIgnoreCase("negative")){
            Assert.assertFalse(expectedErrors.isEmpty(),"Negative test data must contain at least one empty field");
            registerPage.clickSignUpWithEmailBtn();
            List<String> actualErrors = registerPage.getDisplayedRegistrationErrors();

            Assert.assertEquals(actualErrors,expectedErrors,"Registration validation messages are incorrect");
            logger.info("Successfully verified registration validation errors: {}", actualErrors);
        }else if(testType.equalsIgnoreCase("positive")){
            Assert.assertTrue(expectedErrors.isEmpty(),"Positive test data must not contain empty fields");
            registerPage.clickSignUpWithEmailBtn();
        }else {
            Assert.fail("Invalid Test Type: " + testType);
        }
    }

    @Test
    public void verifyingSignInFunctionality(){
        getDriver().get(PropertyFileReader.getInstance().getProperty("pagesurl","RegisterPage_URL"));
        RegisterPage registerPage = new RegisterPage(getDriver());
        registerPage.signIn();

        logger.info("Verifying navigating to Login page");
        String currenturl = getActionDriver().getCurrentURL();
        String expectedUrl = PropertyFileReader.getInstance().getProperty("pagesurl","LoginPage_URL");
        Assert.assertEquals(currenturl,expectedUrl,"Navigation to Login Page failed!");
        logger.info("--------Finished TC001_RegisterUserTest--------");
    }

}
