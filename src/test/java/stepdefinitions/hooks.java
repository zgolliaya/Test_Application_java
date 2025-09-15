package stepdefinitions;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxDriverLogLevel;
import org.openqa.selenium.firefox.FirefoxOptions;

import Utils.ConfigReader;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;

public class hooks {
    public String baseUrl  ="https://demoqa.com";   
    public static WebDriver driver;
  
    @Before
    public void setUp() {
        System.setProperty("webdriver.gecko.driver", "C:\\Automation\\Driver\\geckodriver.exe");

        // Configuration de Firefox pour réduire les logs
        FirefoxOptions options = new FirefoxOptions();
        options.setLogLevel(FirefoxDriverLogLevel.FATAL);

        driver = new FirefoxDriver(options);

        // Lire l’URL de base depuis le properties
        //ConfigReader config = new ConfigReader();
        //baseUrl = config.getProperty("base_URL"); // ex: https://demoqa.com
    }

    // Méthode pour ouvrir une page spécifique
    public void openPage(String pagePath) {
        driver.get(baseUrl + pagePath);
    }

    // Getter pour le driver si besoin dans d'autres classes
    public static WebDriver getDriver() {
        return driver;
    }

    @After
    public void takeScreenshotOnFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                Date now = new Date();
                SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd_HHmmss");
                String timestamp = sdf.format(now);

                TakesScreenshot ts = (TakesScreenshot) driver;
                File sourceFile = ts.getScreenshotAs(OutputType.FILE);
                File targetFile = new File(System.getProperty("user.dir") + "/screenshot/" + timestamp + ".png");
                sourceFile.renameTo(targetFile);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    // Quitter le driver à la fin du test
    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
        }
    }
}


