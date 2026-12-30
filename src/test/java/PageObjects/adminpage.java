package PageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class adminpage {

    public WebDriver driver;
    public WebDriverWait wait;

    public adminpage(WebDriver driver) {

        this.driver = driver;

        PageFactory.initElements(driver, this);

        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    // Delay method
    public void waitForSeconds(int seconds) {

        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Wait interrupted", e);
        }
    }

    @FindBy(xpath = "//span[normalize-space()='Admin']")
    private WebElement admin;

    @FindBy(xpath = "//button[normalize-space()='Add']")
    private WebElement add;

    @FindBy(xpath = "//label[normalize-space()='User Role']/../following-sibling::div//div[contains(@class,'oxd-select-text-input')]")
    private WebElement userRole;

    @FindBy(xpath = "//label[normalize-space()='Employee Name']/following::input[1]")
    private WebElement employeeName;

    @FindBy(xpath = "//label[normalize-space()='Status']/following::div[contains(@class,'oxd-select-text-input')][1]")
    private WebElement status;

    @FindBy(xpath = "//label[normalize-space()='Username']/following::input[1]")
    private WebElement username;

    @FindBy(xpath = "//label[normalize-space()='Password']/following::input[1]")
    private WebElement password;

    @FindBy(xpath = "//label[normalize-space()='Confirm Password']/following::input[1]")
    private WebElement confirmPassword;

    @FindBy(xpath = "//button[normalize-space()='Save']")
    private WebElement save;


    // Click Admin menu
    public void clickadmin() {

        wait.until(ExpectedConditions.elementToBeClickable(admin)).click();

        waitForSeconds(1);
    }


    // Click Add button
    public void clickadd() {

        wait.until(ExpectedConditions.elementToBeClickable(add)).click();

        waitForSeconds(1);
    }


    // Select User Role
    public void selectuserrole(String role) {

        wait.until(ExpectedConditions.elementToBeClickable(userRole)).click();

        waitForSeconds(1);

        By roleOption = By.xpath(
            "//div[@role='option']//span[normalize-space()='" + role + "']"
        );

        wait.until(ExpectedConditions.elementToBeClickable(roleOption)).click();

        waitForSeconds(1);
    }


    // Enter Employee Name and select suggestion
    public void employee(String employe) {

        wait.until(ExpectedConditions.visibilityOf(employeeName));

        employeeName.clear();

        employeeName.sendKeys(employe);

        waitForSeconds(1);

        By employeeOption = By.xpath(
            "//div[contains(@class,'oxd-autocomplete-option')]"
        );

        wait.until(
            ExpectedConditions.visibilityOfElementLocated(employeeOption)
        );

        wait.until(
            ExpectedConditions.elementToBeClickable(employeeOption)
        ).click();

        waitForSeconds(1);
    }


    // Select User Status
    public void selectuserstatus(String stat) {

        wait.until(ExpectedConditions.elementToBeClickable(status)).click();

        waitForSeconds(1);

        By statusOption = By.xpath(
            "//div[@role='option']//span[normalize-space()='" + stat + "']"
        );

        wait.until(ExpectedConditions.elementToBeClickable(statusOption)).click();

        waitForSeconds(1);
    }


    // Enter Username
    public void enterusername(String uname) {

        wait.until(ExpectedConditions.visibilityOf(username)).sendKeys(uname);

        waitForSeconds(1);
    }


    // Enter Password
    public void enterpassword(String pwd) {

        wait.until(ExpectedConditions.visibilityOf(password)).sendKeys(pwd);

        waitForSeconds(1);
    }


    // Enter Confirm Password
    public void confirm(String cpwd) {

        wait.until(ExpectedConditions.visibilityOf(confirmPassword)).sendKeys(cpwd);

        waitForSeconds(1);
    }


    // Click Save button
    public void clicksave() {

        wait.until(ExpectedConditions.elementToBeClickable(save)).click();

        waitForSeconds(1);
    }
}