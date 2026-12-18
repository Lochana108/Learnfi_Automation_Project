package actionDriver;

import base.BaseClass;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import utilities.PropertyFileReader;
import utilities.extentReport.ExtentReportUtility;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.File;
import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class ActionDriver {
    private WebDriver driver;
    private WebDriverWait wait;
    private static final Logger logger = LogManager.getLogger(ActionDriver.class);

    public ActionDriver(WebDriver driver) {
        this.driver = driver;
        long explicitWait = Long.parseLong(PropertyFileReader.getInstance().getProperty("config", "explicit_wait"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWait));
    }

    private void waitForElementToBeClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    public void waitForElementToBeVisible(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void waitForPageLoad() {
        try {
            wait.until(webDriver ->
                    "complete".equals(
                            ((JavascriptExecutor) webDriver)
                                    .executeScript("return document.readyState")
                    )
            );
            logger.info("Page loaded successfully");
        } catch (Exception e) {
            logger.error("Unable to load the page", e);
            throw e;
        }
    }

    public void waitForMiliSeconds(int miliSecond) {
        try {
            Thread.sleep(miliSecond);
            logger.info("Waited for {} seconds", miliSecond);
        } catch (InterruptedException e) {
            logger.error("Unable to wait for {} seconds", miliSecond, e);
        }
    }

    public boolean waitForURL(String expectedURL) {
        try {
            return wait.until(ExpectedConditions.urlToBe(expectedURL));
        } catch (Exception e) {
            logger.error("Expected URL was not reached: " + expectedURL, e);
            return false;
        }
    }

    public boolean isDisplayed(WebElement element) {
        try {
            waitForElementToBeVisible(element);
            return element.isDisplayed();
        } catch (Exception e) {
            logger.error("element is not Displayed : " + e.getMessage());
            return false;
        }
    }

    public boolean isDisplayedWithoutWait(WebElement element) {

        try {
            return element.isDisplayed();

        } catch (Exception e) {
            return false;
        }
    }

    public void click(WebElement element) {
        try {
            waitForPageLoad();
            waitForElementToBeClickable(element);
            element.click();
            logger.info("Element clicked successfully");
        } catch (Exception e) {
            logger.error("Unable to click Element", e);
            throw e;
        }
    }
    public void click(By locator) {

        try {
            WebElement element = wait.until(ExpectedConditions.elementToBeClickable(locator));
            element.click();
            logger.info("Successfully clicked element: {}", locator);

        } catch (Exception e) {

            logger.error("Failed to click element: {}", locator, e);
            throw e;
        }
    }

    public void click(List<WebElement> elementList, int index) {
        try {
            if (index < 1 || index > elementList.size()) {
                throw new IndexOutOfBoundsException("Invalid element index: " + index);
            }
            waitForPageLoad();
            WebElement element = elementList.get(index - 1);

            waitForElementToBeClickable(element);
            element.click();

            logger.info("Element at index {} clicked successfully", index);
        } catch (Exception e) {
            logger.error("Unable to click element at index: {}", index, e);
            throw e;
        }
    }

    public String getText(WebElement element) {
        try {
            waitForPageLoad();
            waitForElementToBeVisible(element);
            return element.getText();
        } catch (Exception e) {
            logger.error("Unable to get the text : " + e.getMessage());
            return "";
        }
    }

    public String getText(List<WebElement> elementList, int index) {
        try {
            waitForPageLoad();
            if (index < 1 || index > elementList.size()) {
                throw new IndexOutOfBoundsException("Invalid element index: " + index);
            }

            WebElement element = elementList.get(index - 1);

            waitForElementToBeVisible(element);
            String text = element.getText();

            logger.info("Text retrieved successfully from element at index {}: {}", index, text);
            return text;
        } catch (Exception e) {
            logger.error("Unable to get text from element at index: {}", index, e);
            return "";
        }
    }

    public void switchToWindow(WebElement element) {
        try {
            String mainWindow = driver.getWindowHandle();
            click(element);

            wait.until(w -> w.getWindowHandles().size() > 1);

            Set<String> allWindows = driver.getWindowHandles();

            for (String windowHandle : allWindows) {
                if (!windowHandle.equals(mainWindow)) {
                    driver.switchTo().window(windowHandle);

                    logger.info("Switched to window");
                    return;
                }
            }
            throw new NoSuchWindowException("New window was not found");

        } catch (Exception e) {
            logger.error("Unable to switch window", e);
            throw e;
        }
    }

    public String getCurrentURL() {
        try {

            String url = driver.getCurrentUrl();
            ExtentReportUtility.logStep("Current URL fetched: " + url);
            logger.info("Current URL fetched: " + url);
            return url;
        } catch (Exception e) {
            ExtentReportUtility.logFailure(driver, "Unable to fetch current URL", "get_current_url_failed");
            logger.error("Unable to fetch current URL: " + e.getMessage());
            return null;
        }
    }

    public void switchToFrameByElement(WebElement element) {
        try {
            wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(element));
        } catch (Exception e) {
            logger.error("Unale to switch to iframe ", e);
            throw e;
        }
    }

    public void setInputField(WebElement element, String value) {
        try {
            waitForElementToBeVisible(element);

            logger.info("Before clear: [{}]", element.getAttribute("value"));

            element.click();
            element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
            element.sendKeys(Keys.BACK_SPACE);

            logger.info("After clear: [{}]", element.getAttribute("value"));

            element.sendKeys(value);

            logger.info("After sendKeys: [{}]", element.getAttribute("value"));
        } catch (Exception e) {
            logger.error("Unable to enter text", e);
            throw e;
        }
    }

    public void selectRadio(List<WebElement> elementList, int index) {

        try {
            if (index < 1 || index > elementList.size()) {
                throw new IndexOutOfBoundsException(
                        "Invalid radio button index: " + index
                );
            }

            WebElement element = elementList.get(index - 1);
            waitForElementToBeClickable(element);
            if (!element.isSelected()) {
                element.click();
                logger.info("Radio button selected successfully", index);
            } else {
                logger.info("Radio button is already selected", index);
            }

        } catch (Exception e) {
            logger.error("Unable to select radio button at index '{}' : " + index);
            throw e;
        }
    }

    public void selectCheckBox(List<WebElement> labelList, List<WebElement> checkBoxList, String labelText) {

        try {
            for (int i = 0; i < labelList.size(); i++) {
                WebElement label = labelList.get(i);

                if (label.getText().equals(labelText)) {
                    WebElement checkBox = checkBoxList.get(i);

                    if (!checkBox.isSelected()) {
                        label.click();
                        logger.info("'{}' checkbox selected successfully", labelText);
                    } else {
                        logger.info("'{}' checkbox is already selected", labelText);
                    }
                    return;
                }
            }
            throw new NoSuchElementException(
                    "Checkbox label not found: " + labelText
            );
        } catch (Exception e) {
            logger.error("Unable to select checkbox '{}'", labelText, e);
            throw e;
        }
    }

    public void selectCheckBox(List<WebElement> checkBoxList, int index) {
        try {
            if (index < 1 || index > checkBoxList.size()) {
                throw new IndexOutOfBoundsException(
                        "Invalid checkbox index: " + index
                );
            }

            WebElement checkBox = checkBoxList.get(index - 1);

            waitForElementToBeClickable(checkBox);

            if (!checkBox.isSelected()) {
                checkBox.click();
                logger.info("Checkbox at index {} selected successfully", index);
            } else {
                logger.info("Checkbox at index {} is already selected", index);
            }

        } catch (Exception e) {
            logger.error("Unable to select checkbox at index: {}", index, e);
            throw e;
        }
    }

    public void dropDownOrButtons(List<WebElement> elementList, String value) {
        try {
            for (WebElement element : elementList) {
                if (element.getText().equals(value)) {
                    waitForElementToBeClickable(element);
                    element.click();

                    logger.info("'{}' selected successfully", value);
                    return;
                }
            }
            throw new NoSuchElementException(
                    "Element not found with value: " + value
            );
        } catch (Exception e) {
            logger.error("Unable to select '{}'", value, e);
            throw e;
        }
    }

    public void selectDropDownByVisibleText(WebElement element,String value){
        try{
            Select select = new Select(element);
            select.selectByVisibleText(value);
            logger.info("'{}' selected successfully", value);
        } catch (Exception e) {
            logger.error("Unable to select '{}'", value);
            throw e;
        }
    }

    public Set<String> getDownloadedFileNames() {
        Set<String> fileNames = new HashSet<>();

        File downloadFolder = new File(BaseClass.DOWNLOAD_PATH);
        File[] totalFiles = downloadFolder.listFiles();

        if (totalFiles != null) {
            for (File file : totalFiles) {
                fileNames.add(file.getName());
            }
        }
        return fileNames;
    }

    public File waitForFileDownload(Set<String> existingFiles) {
        try {
            return wait.until(webDriver -> {
                File downloadFolder = new File(BaseClass.DOWNLOAD_PATH);
                File[] files = downloadFolder.listFiles();

                if (files == null) {
                    return null;
                }
                for (File file : files) {
                    boolean isNewFile = !existingFiles.contains(file.getName());
                    boolean isPDF = file.getName().toLowerCase().endsWith(".pdf");
                    boolean isNotEmpty = file.length() > 0;

                    if (isNewFile && isPDF && isNotEmpty) {
                        logger.info("New PDF file downloaded successfully: {}", file.getName());
                        return file;
                    }
                }
                return null;
            });
        } catch (Exception e) {
            logger.error("PDF file download timed out", e);
            return null;
        }
    }

    public List<String> getDisplayedElementTexts(List<WebElement> elements){
        List<String> displayedTexts = new ArrayList<>();

        for (WebElement element : elements){

                if(isDisplayedWithoutWait(element)){
                    String text = element.getText().trim();

                    if (!text.isEmpty()){
                        displayedTexts.add(text);
                    }
                }
        }
        return displayedTexts;
    }
    public void scrollToElement(WebElement element) {
        try {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
        } catch (Exception e) {
            logger.error("Unable to scroll to element", e);
            throw e;
        }
    }

    public void selectDateOfBirth(WebElement dateOfBirth, String dob) {
        try {
            logger.info("DOB from Excel: {}", dob);

            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM-dd-yyyy");

            LocalDate date = LocalDate.parse(dob, formatter);
            String formattedDate = date.toString();

            logger.info("Formatted DOB: {}", formattedDate);

            waitForElementToBeVisible(dateOfBirth);

            JavascriptExecutor js = (JavascriptExecutor) driver;

            js.executeScript(
                    "arguments[0].value = arguments[1];" +
                            "arguments[0].dispatchEvent(new Event('input', {bubbles:true}));" +
                            "arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
                    dateOfBirth, formattedDate
            );

            String actualDate = dateOfBirth.getAttribute("value");

            logger.info("DOB value after entering: {}", actualDate);

            if (!formattedDate.equals(actualDate)) {
                throw new IllegalStateException(
                        "DOB mismatch. Expected: " + formattedDate +
                                ", Actual: " + actualDate
                );
            }

        } catch (Exception e) {
            logger.error("Unable to select Date of Birth", e);
            throw e;
        }
    }

    public void uploadFilesUsingRobotClass(WebElement elementBtn,String file){
        try{
            click(elementBtn);
            StringSelection selection = new StringSelection(file);
            Toolkit.getDefaultToolkit().getSystemClipboard().setContents(selection,null);

            waitForMiliSeconds(3000);

            Robot robot = new Robot();
            robot.keyPress(KeyEvent.VK_CONTROL);
            robot.keyPress(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_V);
            robot.keyRelease(KeyEvent.VK_CONTROL);

            waitForMiliSeconds(3000);
            robot.keyPress(KeyEvent.VK_ENTER);
            robot.keyRelease(KeyEvent.VK_ENTER);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public String getAttribute(WebElement element, String attribute) {
        try {
            return element.getAttribute(attribute);
        } catch (Exception e) {
            logger.error("Unable to get attribute: " + attribute, e);
            throw e;
        }
    }
}
