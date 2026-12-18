package pages;

import actionDriver.ActionDriver;
import base.BaseClass;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.File;
import java.util.List;
import java.util.Set;

public class ProgramsPage {
    WebDriver driver;
    ActionDriver actionDriver;

    public ProgramsPage(WebDriver driver){
        this.driver = driver;
        actionDriver = BaseClass.getActionDriver();
        PageFactory.initElements(driver,this);
    }
    @FindBy(xpath = "//h1[normalize-space()='Explore Programs']")
    public WebElement pageHeading;

    @FindBy(xpath = "//input[@placeholder='Search programs, skills, or topics...']")
    public WebElement searchField;

    @FindBy(xpath = "//span[normalize-space()='Popular searches']/following-sibling::div/button")
    public List<WebElement> popularSearchButtons;

    @FindBy(xpath = "//button[normalize-space()='All filters']")
    public WebElement allFiltersButton;

    @FindBy(xpath = "//span[normalize-space()='Category']/parent::button")
    public WebElement categoryFilter;

    @FindBy(xpath = "//span[normalize-space()='Level']/parent::button")
    public WebElement levelFilter;

    @FindBy(xpath = "//div[@class='_filterMenu_qru9w_796 dropdown-menu show']//input")
    public List<WebElement> AllLevels;

    @FindBy(xpath = "//span[normalize-space()='Rating']/parent::button")
    public WebElement ratingFilter;

    @FindBy(xpath = "//div[@class='_filterMenu_qru9w_796 dropdown-menu show']//input")
    public List<WebElement> ratings;

    @FindBy(xpath = "//span[normalize-space()='Language']/parent::button")
    public WebElement languageFilter;

    @FindBy(xpath = "//div[@class='_filterMenu_qru9w_796 dropdown-menu show']//input")
    public List<WebElement> languageTypes;

    @FindBy(xpath = "//input[@name='rating-sidebar']")
    public List<WebElement> ratingRadioButtons;

    @FindBy(xpath = "//h3[normalize-space()='Category']/following-sibling::div/label/span")
    public List<WebElement> categoryList;

    @FindBy(xpath = "//h3[normalize-space()='Category']/following-sibling::div/label/input[@type='checkbox']")
    public List<WebElement> categoryCheckboxList;

    @FindBy(xpath = "//h3[normalize-space()='Price']/following-sibling::div/label/span")
    public List<WebElement> priceList;

    @FindBy(xpath = "//h3[normalize-space()='Price']/following-sibling::div/label/input[@type='checkbox']")
    public List<WebElement> priceCheckboxList;

    @FindBy(xpath = "(//span[normalize-space()='Price range (LKR)']/following-sibling::div/input[@type='number'])[1]")
    public WebElement priceMin;

    @FindBy(xpath = "(//span[normalize-space()='Price range (LKR)']/following-sibling::div/input[@type='number'])[2]")
    public WebElement priceMax;

    @FindBy(xpath = "//h3[normalize-space()='Program type']/following-sibling::div/label/span")
    public List<WebElement> programTypeList;

    @FindBy(xpath = "//h3[normalize-space()='Program type']/following-sibling::div/label/input[@type='checkbox']")
    public List<WebElement> programTypeCheckboxList;

    @FindBy(xpath = "//h3[normalize-space()='Learning method']/following-sibling::div/label/span")
    public List<WebElement> learningMethodList;

    @FindBy(xpath = "//h3[normalize-space()='Learning method']/following-sibling::div/label/input[@type='checkbox']")
    public List<WebElement> learningMethodCheckboxList;

    @FindBy(xpath = "//h3[normalize-space()='Language']/following-sibling::div/label/span")
    public List<WebElement> languageList;

    @FindBy(xpath = "//h3[normalize-space()='Language']/following-sibling::div/label/input[@type='checkbox']")
    public List<WebElement> languageCheckboxList;

    @FindBy(xpath = "//h3[normalize-space()='Level']/following-sibling::div/label/span")
    public List<WebElement> levelList;

    @FindBy(xpath = "//h3[normalize-space()='Level']/following-sibling::div/label/input[@type='checkbox']")
    public List<WebElement> levelCheckboxList;

    @FindBy(xpath = "(//span[normalize-space()='Duration range (hours)']/following-sibling::div/input[@type='number'])[1]")
    public WebElement videoDurationMin;

    @FindBy(xpath = "(//span[normalize-space()='Duration range (hours)']/following-sibling::div/input[@type='number'])[2]")
    public WebElement videoDurationMax;

    @FindBy(xpath = "//button[normalize-space()='Show results']")
    public WebElement showResultBtn;

    @FindBy(xpath = "//span[contains(text(),'Sort by')]/parent::button")
    public WebElement sortByBtn;

    @FindBy(xpath = "//span[contains(text(),'Sort by')]/parent::button/following-sibling::div/button")
    public List<WebElement> sortItems;

    @FindBy(xpath = "//button[normalize-space()='Clear all']")
    public WebElement clearAllBtn;

    @FindBy(xpath = "//div[@class='mt-4 row']//h5")
    public List<WebElement> searchedPrograms;

    @FindBy(xpath = "//div[@class='mt-4 row']//h5/parent::div")
    public List<WebElement> selectedPrograms;

    @FindBy(xpath = "(//div[@class='content-body']//label)[1]")
    public WebElement programheading;

    @FindBy(xpath = "//button[normalize-space()='Download Course Outline (PDF)']")
    public WebElement downloadCourseOutline;

    public boolean isPageHeadingDisplayed(){
        return actionDriver.isDisplayed(pageHeading);
    }
    public String getPageHeading() {
        return actionDriver.getText(pageHeading);
    }
    public boolean isSearchFieldDisplayed(){
        return actionDriver.isDisplayed(searchField);
    }
    public void searchProgram(String keyword) {
        actionDriver.setInputField(searchField,keyword+Keys.ENTER);
    }
    public void clickAllFilters(){
        actionDriver.click(allFiltersButton);
    }
    public void selectRatingsInAllFilters(int index){
        actionDriver.selectRadio(ratingRadioButtons,index);
    }
    public void selectCategory(String category){
        actionDriver.selectCheckBox(categoryList,categoryCheckboxList,category);
    }
    public void selectPrice(String priceType,int min,int max){
        if (priceType.equals("Paid")){
            actionDriver.selectCheckBox(priceList,priceCheckboxList,priceType);
            actionDriver.setInputField(priceMin,String.valueOf(min));
            actionDriver.setInputField(priceMax,String.valueOf(max));
        }else {
            actionDriver.selectCheckBox(priceList,priceCheckboxList,priceType);
        }
    }
    public void selectProgramType(String programType){
        actionDriver.selectCheckBox(programTypeList,programTypeCheckboxList,programType);
    }
    public void selectLearningMethod(String method){
        actionDriver.selectCheckBox(learningMethodList,learningMethodCheckboxList,method);
    }
    public void selectLanguageInAllFilters(String language){
        actionDriver.selectCheckBox(languageList,languageCheckboxList,language);
    }
    public void selectLevelInAllFilter(String level){
        actionDriver.selectCheckBox(levelList,levelCheckboxList,level);
    }
    public void setVideoDuration(int min,int max){
        actionDriver.setInputField(videoDurationMin,String.valueOf(min));
        actionDriver.setInputField(videoDurationMax,String.valueOf(max));
    }
    public void showResult(){
        actionDriver.click(showResultBtn);
    }
    public void clickSortBy(String sortType){
        actionDriver.click(sortByBtn);
        actionDriver.dropDownOrButtons(sortItems,sortType);
    }
    public String getSelectSearchedProgramsText(int index){
        return actionDriver.getText(searchedPrograms,index);
    }
    public void selectSearchedPrograms(int index){
        actionDriver.click(selectedPrograms,index);
    }
    public String getSelectedProgramHeading(){
        return actionDriver.getText(programheading);
    }
    public void clickPopularSearches(String search){
        actionDriver.dropDownOrButtons(popularSearchButtons,search);
    }
    public void setLevelFilter(int index){
        actionDriver.click(levelFilter);
        actionDriver.selectCheckBox(AllLevels,index);
    }
    public void setRatingFilter(int index){
        actionDriver.click(ratingFilter);
        actionDriver.selectCheckBox(ratings,index);
    }
    public void setLanguageFilter(int index){
        actionDriver.click(languageFilter);
        actionDriver.selectCheckBox(languageTypes,index);
    }
    public File downloadFile(){
        Set<String> existingFiles = actionDriver.getDownloadedFileNames();
        actionDriver.click(downloadCourseOutline);
        return actionDriver.waitForFileDownload(existingFiles);
    }
}
