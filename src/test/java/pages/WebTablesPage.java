package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class WebTablesPage extends FormulairePage {

    private By addButton = By.id("addNewRecordButton");
    private By searchBox = By.id("searchBox");

    public WebTablesPage(WebDriver driver) {
        super(driver);
    }

    public void clickAddButton() {
        driver.findElement(addButton).click();
    }

    public void fillForm(String firstName, String lastName, String email, String age, String salary, String department) {
        driver.findElement(By.id("firstName")).sendKeys(firstName);
        driver.findElement(By.id("lastName")).sendKeys(lastName);
        driver.findElement(By.id("userEmail")).sendKeys(email);
        driver.findElement(By.id("age")).sendKeys(age);
        driver.findElement(By.id("salary")).sendKeys(salary);
        driver.findElement(By.id("department")).sendKeys(department);
        driver.findElement(By.id("submit")).click();
    }

    public void searchUserByEmail(String email) {
        driver.findElement(searchBox).clear();
        driver.findElement(searchBox).sendKeys(email);
    }

    public void editUser(String email) {
        WebElement editButton = driver.findElement(By.xpath("//div[text()='"+email+"']/following-sibling::div/span[@title='Edit']"));
        editButton.click();
    }

    public void deleteUser(String email) {
        WebElement deleteButton = driver.findElement(By.xpath("//div[text()='"+email+"']/following-sibling::div/span[@title='Delete']"));
        deleteButton.click();
    }

    public boolean isUserPresent(String email) {
        return driver.findElements(By.xpath("//div[text()='"+email+"']")).size() > 0;
    }
}
