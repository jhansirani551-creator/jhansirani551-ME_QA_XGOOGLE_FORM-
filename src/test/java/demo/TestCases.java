package demo;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeDriverService;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.logging.LoggingPreferences;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;

import java.time.Duration;
import java.time.LocalDate;
import java.util.List;
import java.util.logging.Level;

public class TestCases {

    ChromeDriver driver;
    WebDriverWait wait;

    @BeforeTest
    public void startBrowser() {

        System.setProperty("java.util.logging.config.file", "logging.properties");

        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");

        System.setProperty(
                ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY,
                "build/chromedriver.log"
        );

        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    @Test
    public void testCase01() throws InterruptedException {

        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

        // ---------- NAME ----------
        WebElement nameInput = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("(//input[@type='text'])[1]")
                )
        );
        nameInput.sendKeys("Crio Learner");

        // ---------- TEXTAREA ----------
        long epoch = System.currentTimeMillis();
        WebElement textArea = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//textarea"))
        );
        textArea.sendKeys("I want to be the best QA Engineer! " + epoch);

        // ---------- RADIO BUTTON ----------
        WebElement radioButton = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@role='radio' and contains(@aria-label,'0')]")
                )
        );
        driver.executeScript("arguments[0].scrollIntoView({block:'center'});", radioButton);
        driver.executeScript("arguments[0].click();", radioButton);

        // ---------- CHECKBOXES ----------
        selectCheckbox("Java");
        selectCheckbox("Selenium");
        selectCheckbox("TestNG");

      // ---------- DROPDOWN ----------
WebElement dropdown = wait.until(
        ExpectedConditions.elementToBeClickable(
                By.xpath("(//div[@role='listbox'])[1]")
        )
);

driver.executeScript("arguments[0].scrollIntoView({block:'center'});", dropdown);
Thread.sleep(800);

new Actions(driver)
        .moveToElement(dropdown)
        .pause(Duration.ofMillis(300))
        .click()
        .perform();

// ---------- FIXED: SELECT MRS ----------
By optionsLocator = By.xpath("//div[@role='option']");

List<WebElement> options = wait.until(
        ExpectedConditions.visibilityOfAllElementsLocatedBy(optionsLocator)
);

//  ADD BUFFER SO GOOGLE FORMS REGISTERS DROPDOWN OPEN
Thread.sleep(1200);

for (WebElement opt : options) {

    // small pause between iterations
    Thread.sleep(200);

    if (opt.getText().trim().equalsIgnoreCase("Mrs")) {

        driver.executeScript(
                "arguments[0].scrollIntoView({block:'center'});", opt
        );

        // let animation settle
        Thread.sleep(6000);

        wait.until(ExpectedConditions.elementToBeClickable(opt));

        // JS click is most reliable here
        driver.executeScript("arguments[0].click();", opt);

        //  IMPORTANT: allow Forms to register selection
        Thread.sleep(1000);

        break;
    }
}


        // ---------- DATE ----------
        LocalDate date = LocalDate.now().minusDays(7);
        WebElement dateInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//input[@type='date']")
                )
        );
        dateInput.sendKeys(date.toString());

        // ---------- TIME ----------
        WebElement hourInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//input[@aria-label='Hour']")
                )
        );
        WebElement minuteInput = driver.findElement(
                By.xpath("//input[@aria-label='Minute']")
        );

        hourInput.sendKeys("07");
        minuteInput.sendKeys("30");

        // ---------- SUBMIT ----------
        WebElement submitBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[normalize-space()='Submit']/ancestor::div[@role='button']")
                )
        );

        driver.executeScript("arguments[0].scrollIntoView({block:'center'});", submitBtn);

        new Actions(driver)
                .moveToElement(submitBtn)
                .pause(Duration.ofMillis(300))
                .click()
                .perform();

        // ---------- SUCCESS ----------
        WebElement successMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Thanks for your response')]")
                )
        );

        System.out.println("SUCCESS: " + successMsg.getText());
    }

    // ---------- CHECKBOX HELPER ----------
    private void selectCheckbox(String text) {
        WebElement checkbox = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@role='checkbox' and contains(@aria-label,'" + text + "')]")
                )
        );
        driver.executeScript("arguments[0].scrollIntoView({block:'center'});", checkbox);
        driver.executeScript("arguments[0].click();", checkbox);
    }

    @AfterTest
    public void endTest() {
        driver.quit();
    }
}