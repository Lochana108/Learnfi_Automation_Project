package pages;

import actionDriver.ActionDriver;
import base.BaseClass;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;
    ActionDriver actionDriver;

    public LoginPage(WebDriver driver){
        this.driver = driver;
        this.actionDriver = BaseClass.getActionDriver();
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//input[@id='username']")
    public WebElement emailField;

    @FindBy(xpath = "//input[@id='password']")
    public WebElement passwordField;

    @FindBy(xpath = "//button[normalize-space()='Continue']")
    public WebElement continueButton;

    @FindBy(xpath = "//button[@aria-label='Close and remind me later']")
    public WebElement closeAndRemindMeLaterBtn;

    public boolean isEmailFieldDisplayed() {
        return actionDriver.isDisplayed(emailField);
    }

    public boolean isPasswordFieldDisplayed() {
        return actionDriver.isDisplayed(passwordField);
    }

    public boolean isContinueButtonDisplayed() {
        return actionDriver.isDisplayed(continueButton);
    }

    public void enterEmail(String emailAddress){
        actionDriver.setInputField(emailField,emailAddress);
    }
    public void enterPassword(String password){
        actionDriver.setInputField(passwordField,password);
    }
    public void clickContinueBtn(){
        actionDriver.click(continueButton);
    }
    public void clickCloseBtn(){
        actionDriver.click(closeAndRemindMeLaterBtn);
    }

}
