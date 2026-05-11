package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.logging.Level;
// import io.github.bonigarcia.wdm.WebDriverManager;
import demo.wrappers.Wrappers;
import io.opentelemetry.exporter.logging.SystemOutLogRecordExporter;

public class TestCases {
    ChromeDriver driver;
     Wrappers wrappers = new Wrappers();


    /*
     * TODO: Write your tests here with testng @Test annotation. 
     * Follow `testCase01` `testCase02`... format or what is provided in instructions
     */
    @Test
     public void testCase01() throws InterruptedException{
         // Explicit wait to handle dynamic elements
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Navigate to the Google Form URL
        driver.get(
            "https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform"
        );

        // Wait for the page to load completely
        Thread.sleep(3000);
        System.out.println("Page loaded successfully");

        // Enter candidate name
        wrappers.enterName(driver, "Crio Learner");

        // Enter motivation message with timestamp
        wrappers.entermsgWithTime(driver, "I want to be the best QA Engineer!");

        // Select experience range radio button
        wrappers.selectExperience(driver, "0 - 2");

        // Select multiple subjects from checkboxes
        List<String> subjectsTobeSelected = List.of("Java", "Selenium", "TestNG");
        wrappers.selectSubjects(driver, subjectsTobeSelected);

        // Select salutation from dropdown
        wrappers.selectAdress(driver, "Mrs");

        // Select date as current date minus given days
        wrappers.selectDate(driver, 7);

        // Set hour and minute values
        wrappers.setTime(driver, "07", "30");

        // Log successful form filling
        System.out.println("Form Successfully filled");

        // Click on Submit button
        WebElement submitBtn = driver.findElement(By.xpath("//span[text()='Submit']"));
        wrappers.clickOnBtn(driver, submitBtn);

        // Wait for success message after submission
        Thread.sleep(2000);
        System.out.println("Form submitted successfully");
        WebElement successMsg = wait.until(
             ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='vHW8K']")));
         
    //    WebDriverWait wait1 = new WebDriverWait(driver, Duration.ofSeconds(10));
   // WebDriverWait explicitWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // WebElement successMsg = wait1.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Your response has been recorded')]")));
    
        // Print success confirmation message
        System.out.println(successMsg.getText());
    }

     
    /*
     * Do not change the provided methods unless necessary, they will help in automation and assessment
     */
    @BeforeTest
    public void startBrowser()
    {
        System.setProperty("java.util.logging.config.file", "logging.properties");

        // NOT NEEDED FOR SELENIUM MANAGER
        // WebDriverManager.chromedriver().timeout(30).setup();

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();

        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY, "build/chromedriver.log"); 

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
    }

    @AfterTest
    public void endTest()
    {
        driver.close();
        driver.quit();

    }
}