package pages.userProfile;

import actionDriver.ActionDriver;
import base.BaseClass;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.time.LocalDate;
import java.time.Period;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PublicProfilePage {
    private static final Logger logger = LogManager.getLogger(PublicProfilePage.class);

    WebDriver driver;
    ActionDriver actionDriver;

    public PublicProfilePage(WebDriver driver){
        this.driver = driver;
        this.actionDriver = BaseClass.getActionDriver();
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//button[contains(text(),'Profile')]")
    public WebElement profTabEle;

    @FindBy(xpath = "//button[normalize-space()='Photo']")
    public WebElement photoTabEle;


    @FindBy(xpath = "//input[@id='firstName']")
    public WebElement firstNameEle;

    @FindBy(xpath = "//input[@id='firstName']/following-sibling::div")
    public WebElement firstNameError;

    @FindBy(xpath = "//input[@id='lastName']")
    public WebElement lastNameEle;

    @FindBy(xpath = "//input[@id='lastName']/following-sibling::div")
    public WebElement lastNameError;

    @FindBy(xpath = "//input[@id='urlName']")
    public WebElement userNameEle;

    @FindBy(xpath = "//input[@id='urlName']/parent::div/following-sibling::div")
    public WebElement userNameError;

    @FindBy(xpath = "//input[@id='headline']")
    public WebElement headlineEle;

    @FindBy(xpath = "//textarea[@id='biography']")
    public WebElement biographyEle;

    @FindBy(xpath = "//div[@id='profileLanguage']")
    public WebElement profLanguageEle;

    @FindBy(xpath = "//div[@id='profileLanguage']//div[@role='option']//span[@class='text']")
    public List<WebElement> profLanguageList;

    @FindBy(xpath = "//input[@type='date']")
    public WebElement dobEle;

    @FindBy(xpath = "//input[@id='dob']/following-sibling::div")
    public WebElement dobError;

    @FindBy(xpath = "//div[@id='gender']")
    public WebElement genderEle;

    @FindBy(xpath = "//div[@class='visible menu transition']//span")
    public List<WebElement> genderList;

//    @FindBy(xpath = "//select[@aria-label='Phone number country']")
//    public WebElement phnNumCountryEle;

//    @FindBy(xpath = "//input[@placeholder='+94711049641']")
//    public WebElement telNumEle;

    @FindBy(xpath = "//input[@id='school']")
    public WebElement schoolEle;

    @FindBy(xpath = "//input[@id='school']/following-sibling::div")
    public WebElement schoolError;

    @FindBy(xpath = "//input[@id='university']")
    public WebElement universityEle;

    @FindBy(xpath = "//button[normalize-space()='Save']")
    public WebElement saveBtnEle;

    @FindBy(xpath = "//div[@class='sweet-alert ']")
    public WebElement sweetAlert;

    @FindBy(xpath = "//h2[normalize-space()='Profile Update Failed']")
    public WebElement alertFailedMessage;

    @FindBy(xpath = "//h2[normalize-space()='Success !']")
    public WebElement alertSuccessMessage;

    @FindBy(xpath = "//a[normalize-space()='OK']")
    public WebElement okBtn;


    @FindBy(xpath = "//label[normalize-space()='Upload image']")
    public WebElement uploadImage;

    @FindBy(xpath = "//button[normalize-space()='Remove image']")
    public WebElement removeImage;

    @FindBy(xpath = "//img[@class='reactEasyCrop_Image reactEasyCrop_Contain']")
    public WebElement cropImageEle;

    @FindBy(xpath = "//button[normalize-space()='Save photo']")
    public WebElement savePhoto;

    @FindBy(xpath = "//div[@class='sweet-alert ']")
    public WebElement popupAlert;

    @FindBy(xpath = "//div[contains(@class,'sweet-alert')]//h2")
    public WebElement popupMessageText;

    @FindBy(xpath = "//div[contains(@class,'sweet-alert')]//p/a[normalize-space()='OK']")
    public WebElement okBtnInPopup;

    @FindBy(xpath = "//img[@class='profile-settings-sidebar__avatar']")
    public WebElement profilePicture;

    public void selectProfileTab(){
        actionDriver.click(profTabEle);
    }
    public void updateForm(String firstName,String lastName,String userName,String heading,String biography,String language,String dob,String gender,String mobileNumCountry,String mobileNumber,String school,String university){
        actionDriver.setInputField(firstNameEle,firstName);
        actionDriver.setInputField(lastNameEle,lastName);
        actionDriver.setInputField(userNameEle,userName);
        actionDriver.setInputField(headlineEle,heading);

        actionDriver.scrollToElement(biographyEle);

        actionDriver.setInputField(biographyEle,biography);
        actionDriver.click(profLanguageEle);
        actionDriver.dropDownOrButtons(profLanguageList,language);
        actionDriver.selectDateOfBirth(dobEle,dob);

        actionDriver.scrollToElement(genderEle);

        actionDriver.click(genderEle);
        actionDriver.dropDownOrButtons(genderList,gender);

//        actionDriver.selectDropDownByVisibleText(phnNumCountryEle,mobileNumCountry);
//        actionDriver.setInputField(telNumEle,mobileNumber);
        actionDriver.setInputField(schoolEle,school);
        actionDriver.setInputField(universityEle,university);

    }

    public List<String> getExpectedErrors(String firstName,String lastName,String userName,String dob,String school){
        List<String> expectedErrors = new ArrayList<>();
        if (firstName.trim().isEmpty()){
            expectedErrors.add("First name is required");
        }
        if (lastName.trim().isEmpty()){
            expectedErrors.add("Last name is required");
        }
        if (userName.trim().isEmpty()){
            expectedErrors.add("Username is required");
        }
        if (dob.trim().isEmpty()){
            expectedErrors.add("Date of birth is required");
        }else {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");
            LocalDate dateOfBirth = LocalDate.parse(dob,formatter);

            LocalDate today = LocalDate.now();
            int age = Period.between(dateOfBirth,today).getYears();

            if(age<13){
                expectedErrors.add("You must be at least 13 years old");
            }
        }
        if (school.trim().isEmpty()){
            expectedErrors.add("School is required");
        }
        return expectedErrors;
    }

    public List<String> getDisplayedErrors(){
        return actionDriver.getDisplayedElementTexts(Arrays.asList(firstNameError,lastNameError,userNameError,dobError,schoolError));
    }

    public void clickSave(){
        actionDriver.click(saveBtnEle);
    }
    public Boolean isProfilePopupDisplayed(){
        return actionDriver.isDisplayed(sweetAlert);
    }
    public String getProfileUpdateFailedPopupText(){
        return actionDriver.getText(alertFailedMessage);
    }
    public String getProfileSuccessPopupText(){
        return actionDriver.getText(alertSuccessMessage);
    }
    public void clickOkbtn(){
        actionDriver.click(okBtn);
    }
    public void selectPhotoTab(){
        actionDriver.click(photoTabEle);
    }
    public String uploadProfilePhoto(String imagePath) {
        try {
            actionDriver.uploadFilesUsingRobotClass(uploadImage, imagePath);
            logger.info("Profile photo uploading.");

            if (actionDriver.isDisplayed(cropImageEle)) {

                actionDriver.click(savePhoto);
                logger.info("Save photo button clicked successfully.");

                return popupMessageAlert();
            } else {
                throw new RuntimeException("Profile photo is not displayed in the crop popup.");
            }

        } catch (Exception e) {
            logger.error("Unable to upload and save profile photo.", e);
            throw e;
        }
    }

    public String getProfilePictureSrc() {
        return actionDriver.getAttribute(profilePicture, "src");
    }

    public String removeProfileImage(){
        try{
            actionDriver.click(removeImage);
            return popupMessageAlert();
        } catch (Exception e) {
            logger.error("Unable to remove profile photo.");
            throw e;
        }
    }
    private String popupMessageAlert(){
        actionDriver.waitForElementToBeVisible(popupAlert);
        String messageText = actionDriver.getText(popupMessageText);

        actionDriver.click(okBtnInPopup);
        logger.info("Profile photo popup OK button clicked.");

        return messageText;
    }

}
