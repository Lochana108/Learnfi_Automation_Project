package pages;

import actionDriver.ActionDriver;
import base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class RegisterPage {

    WebDriver driver;
    ActionDriver actionDriver;

    public RegisterPage(WebDriver driver){
        this.driver = driver;
        this.actionDriver = BaseClass.getActionDriver();
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//span[normalize-space()='Continue with Google']")
    public WebElement continueWithGoogle;

    @FindBy(xpath = "//button[normalize-space()='Continue with email']")
    public WebElement continueWithEmail;

    @FindBy(xpath = "//span[normalize-space()='Go to Home']")
    public WebElement goToHome;

    @FindBy(xpath = "//span[normalize-space()='Sign in']")
    public WebElement SignIn;

    @FindBy(xpath = "//div[@data-identifier='deshanlochana2@gmail.com']")
    public WebElement account;

    @FindBy(xpath = "//input[@id='identifierId']")
    public WebElement emailOrPhone;

    @FindBy(xpath = "//button//span[normalize-space()='Next']")
    public WebElement nextBtn;

    @FindBy(xpath = "//input[@id='firstName']")
    public WebElement firstNameEle;

    @FindBy(xpath = "//input[@id='lastName']")
    public WebElement lastNameEle;

    @FindBy(xpath = "//input[@id='email']")
    public WebElement emailEle;

    @FindBy(xpath = "//input[@id='password']")
    public WebElement passwordEle;

    @FindBy(xpath = "//input[@id='confirmPassword']")
    public WebElement confirmPasswordEle;

    @FindBy(xpath = "//input[@type='checkbox']")
    public WebElement termsNconditionsCheckBoxEle;

    @FindBy(xpath = "//button[normalize-space()='Sign up with email']")
    public WebElement signupWithEmailBtn;

    @FindBy(xpath = "//input[@id='firstName']/following-sibling::label")
    public WebElement firstNameError;

    @FindBy(xpath = "//input[@id='lastName']/following-sibling::label")
    public WebElement lastNameError;

    @FindBy(xpath = "//input[@id='email']/following-sibling::label")
    public WebElement emailError;

    @FindBy(xpath = "//input[@id='password']/following-sibling::label")
    public WebElement passwordError;

    @FindBy(xpath = "//input[@id='confirmPassword']/following-sibling::label")
    public WebElement confirmPasswordError;

    public boolean isContinueWithGoogleDisplayed() {
        return actionDriver.isDisplayed(continueWithGoogle);
    }

    public boolean isContinueWithEmailDisplayed() {
        return actionDriver.isDisplayed(continueWithEmail);
    }

    public boolean isGoToHomeDisplayed() {
        return actionDriver.isDisplayed(goToHome);
    }

    public boolean isSignInDisplayed() {
        return actionDriver.isDisplayed(SignIn);
    }
    public void toGetRegisterForm(){
        actionDriver.click(continueWithEmail);
    }

    public boolean isFirstNameFieldDisplayed(){
        return actionDriver.isDisplayed(firstNameEle);
    }
    public boolean isLastNameFieldDisplayed(){
        return actionDriver.isDisplayed(lastNameEle);
    }
    public boolean isEmailFieldDisplayed(){
        return actionDriver.isDisplayed(emailEle);
    }
    public boolean isPasswordInputFieldDisplayed(){
        return actionDriver.isDisplayed(passwordEle);
    }
    public boolean isConfirmPasswordInputFieldDisplayed(){
        return actionDriver.isDisplayed(confirmPasswordEle);
    }
    public boolean isCheckBoxdDisplayed(){
        return actionDriver.isDisplayed(termsNconditionsCheckBoxEle);
    }
    public boolean isSignUpWithEmailBtnDisplayed(){
        return actionDriver.isDisplayed(signupWithEmailBtn);
    }
    public void fillRegistrationFormAndSubmit(String firstName, String lastName, String email, String password, String confirmPassword) {

        actionDriver.setInputField(firstNameEle, firstName);
        actionDriver.setInputField(lastNameEle, lastName);
        actionDriver.setInputField(emailEle, email);
        actionDriver.setInputField(passwordEle, password);
        actionDriver.setInputField(confirmPasswordEle, confirmPassword);

        if (!termsNconditionsCheckBoxEle.isSelected()) {
            actionDriver.click(termsNconditionsCheckBoxEle);
        }
    }

    public List<String> getExpectedErrors(String firstName,String lastName,String email,String password,String confirmPassword){
        List<String> expectedErrors = new ArrayList<>();
        if (firstName.trim().isEmpty()) {
            expectedErrors.add("First name cannot be empty");
        }
        if (lastName.trim().isEmpty()) {
            expectedErrors.add("Last name cannot be empty");
        }
        if (email.trim().isEmpty()) {
            expectedErrors.add("Email cannot be empty");
        }
        if (password.trim().isEmpty()) {
            expectedErrors.add("Password cannot be empty");
        }
        if (confirmPassword.trim().isEmpty()) {
            expectedErrors.add("Confirm password cannot be empty");
        }
        return expectedErrors;
    }

    public void clickSignUpWithEmailBtn(){
        actionDriver.click(signupWithEmailBtn);
    }

    public List<WebElement> getRegistrationErrorElements(){
        return Arrays.asList(firstNameError,lastNameError,emailError,passwordError,confirmPasswordError);
    }
    public List<String> getDisplayedRegistrationErrors(){
        return actionDriver.getDisplayedElementTexts(getRegistrationErrorElements());
    }
    public void selectGoogleAccount(String email) {
        actionDriver.click(account);
    }

    public void setEmailOrPhone(String email){
        actionDriver.setInputField(emailOrPhone,email);
        actionDriver.click(nextBtn);
    }

    public void signIn(){
        actionDriver.click(SignIn);
    }

}
