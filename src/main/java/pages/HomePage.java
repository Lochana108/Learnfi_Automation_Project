package pages;

import actionDriver.ActionDriver;
import base.BaseClass;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
    private static final Logger logger = LogManager.getLogger(HomePage.class);

    WebDriver driver;
    ActionDriver actionDriver;

    public HomePage(WebDriver driver){
        PageFactory.initElements(driver,this);
        this.driver = driver;
        this.actionDriver = BaseClass.getActionDriver();
    }

    @FindBy(xpath = "//a[contains(@class,'nav-link header-signup-btn text-white mx-1 nav-link')]")
    public WebElement signUpBtn;

    @FindBy(linkText = "Log in")
    public WebElement logInBtn;

    @FindBy(xpath = "(//a[@href='/academic-programs'])[1]")
    public WebElement programBtn;

    @FindBy(xpath = "//img[contains(@alt,'Learnfi Logo')]")
    public WebElement learnfiLogo;

    @FindBy(xpath = "//div[contains(@class,'d-flex align-items-center')]//a[contains(@class,'nav-link')]//*[name()='svg']")
    public WebElement notificationBtn;

    @FindBy(linkText = "Who we are")
    public WebElement whoWeAreEle;

    @FindBy(xpath = "//h1[normalize-space()='Learn. Build. Grow.']")
    public WebElement mainHeading;

    @FindBy(xpath = "//input[@placeholder='Search for any Program...']")
    public WebElement programSearchField;

    @FindBy(xpath = "//div[@class='searchInputContainer']/child::div")
    public WebElement searchButton;

    public boolean visibilityOfSignUp(){
        return actionDriver.isDisplayed(signUpBtn);
    }

    public boolean visibilityOfLogin(){
        return actionDriver.isDisplayed(logInBtn);
    }

    public boolean visibilityOfProgramBtn(){
        return actionDriver.isDisplayed(programBtn);
    }

    public boolean visibilityOfLearnfiLogo(){
        return actionDriver.isDisplayed(learnfiLogo);
    }

    public boolean visibilityOfNotificationBtn(){
        return actionDriver.isDisplayed(notificationBtn);
    }

    public boolean visibilityOfWhoWeAreBtn(){
        return actionDriver.isDisplayed(whoWeAreEle);
    }

    public boolean visibilityOfMainHeading(){
        return actionDriver.isDisplayed(mainHeading);
    }

    public boolean visibilityOfProgramSearchField(){
        return actionDriver.isDisplayed(programSearchField);
    }

    public boolean visibilityOfSearchButton(){
        return actionDriver.isDisplayed(searchButton);
    }

    public void signUp(){
        actionDriver.click(signUpBtn);
    }

    public void logIn(){
        actionDriver.click(logInBtn);
    }

    public void clickProgramsTab(){
        actionDriver.click(programBtn);
    }


}
