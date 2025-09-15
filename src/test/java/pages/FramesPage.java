package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class FramesPage {
    private WebDriver driver;

    public FramesPage(WebDriver driver) {
        this.driver = driver;
    }

   
    public void switchToFrame(String frameId) {
        driver.switchTo().frame(frameId);
    }


    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }


    public String getFrameContent(String elementId) {
        WebElement element = driver.findElement(By.id(elementId));
        return element.getText();
    }
}
