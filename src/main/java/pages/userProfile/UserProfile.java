package pages.userProfile;

import actionDriver.ActionDriver;
import base.BaseClass;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class UserProfile {
    private static final Logger logger = LogManager.getLogger(UserProfile.class);

    WebDriver driver;
    ActionDriver actionDriver;

    public UserProfile(WebDriver driver) {
        this.driver = driver;
        this.actionDriver = BaseClass.getActionDriver();
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//div[@class='container-fluid']//li/a/div/img")
    public WebElement profileIcon;

    @FindBy(xpath = "//div[@class='profile-details']//div/span[normalize-space()='Online']")
    public WebElement status;

    @FindBy(xpath = "//span[normalize-space()='My Promo Code']/parent::div/parent::button")
    public WebElement myPromoCodeBtnEle;

    @FindBy(xpath = "//span[normalize-space()='My Course']/parent::div/parent::button")
    public WebElement myCourseEle;

    @FindBy(xpath = "//span[normalize-space()='Payment History']/parent::div/parent::button")
    public WebElement paymentHistoryEle;

    @FindBy(xpath = "//span[normalize-space()='Profile']/parent::div/parent::button")
    public WebElement profileEle;

    @FindBy(xpath = "//span[normalize-space()='Logout']/parent::div/parent::button")
    public WebElement logoutEle;

    @FindBy(xpath = "//h2[normalize-space()='My Promo Code']")
    public WebElement myPromoCodeHeading;

    @FindBy(xpath = "//h1[normalize-space()='My Courses']")
    public WebElement myCourseHeading;

    @FindBy(xpath = "//h1[normalize-space()='Payment History']")
    public WebElement paymentHistoryHeading;

    @FindBy(xpath = "//div[@class='sweet-alert logout-confirm-alert']")
    public WebElement logoutPopupAlertEle;

    @FindBy(xpath = "//h2[normalize-space()='Log out of your account?']")
    public WebElement cofirmTitleInPopup;

    @FindBy(xpath = "//a[normalize-space()='Yes, Log out']")
    public WebElement yeslogOutBtn;

    @FindBy(xpath = "//a[normalize-space()='Stay signed in']")
    public WebElement staySignInBtn;

    public void clickProfileIcon() {
        boolean isProfileDisplayed = actionDriver.isDisplayed(profileIcon);
        if (isProfileDisplayed) {
            actionDriver.click(profileIcon);
        } else {
            logger.warn("Profile icon is not displayed. Unable to click.");
        }
    }

    public String clickMyPromoCode() {
        actionDriver.click(myPromoCodeBtnEle);
        return actionDriver.getText(myPromoCodeHeading);
    }

    public String clickMyCourse() {
        actionDriver.click(myCourseEle);
        return actionDriver.getText(myCourseHeading);
    }

    public String clickPaymentHistory() {
        actionDriver.click(paymentHistoryEle);
        return actionDriver.getText(paymentHistoryHeading);
    }

    public void clickProfile() {
        actionDriver.click(profileEle);
    }
    public void clickLogout() {
        actionDriver.click(logoutEle);
    }
    public boolean isLogoutConfirmationDisplayed(){
        return actionDriver.isDisplayed(logoutPopupAlertEle)
                && actionDriver.isDisplayed(cofirmTitleInPopup)
                && actionDriver.isDisplayed(yeslogOutBtn)
                && actionDriver.isDisplayed(staySignInBtn);
    }
    public void staySignedIn(){
        actionDriver.click(staySignInBtn);
    }

    public void confirmLogout(){
        actionDriver.click(yeslogOutBtn);
    }

    public boolean isProfileIconDisplayed(){
        actionDriver.waitForPageLoad();
        return actionDriver.isDisplayedWithoutWait(profileIcon);
    }

}
