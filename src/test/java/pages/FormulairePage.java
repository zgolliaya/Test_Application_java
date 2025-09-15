package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class FormulairePage {
    WebDriver driver;

    public FormulairePage(WebDriver driver) {
        this.driver = driver;
    }

    private By firstName = By.id("firstName");
    private By lastName = By.id("lastName");
    private By email = By.id("userEmail");
    private By genderMale = By.xpath("//label[@for='gender-radio-1']");
    private By mobile = By.id("userNumber");
    private By submitButton = By.id("submit");

    
    public void enterFirstName(String name) { driver.findElement(firstName).sendKeys(name); }
    public void enterLastName(String name) { driver.findElement(lastName).sendKeys(name); }
    public void enterEmail(String mail) { driver.findElement(email).sendKeys(mail); }
    public void selectGenderMale() { driver.findElement(genderMale).click(); }
    public void enterMobile(String number) { driver.findElement(mobile).sendKeys(number); }
    public void clickSubmit() {WebElement submitButton = driver.findElement(By.id("submit"));
    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", submitButton);
    submitButton.click();}

}