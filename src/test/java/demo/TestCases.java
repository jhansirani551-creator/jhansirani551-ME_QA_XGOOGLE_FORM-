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

    // This is a comment
    // Another comment
    // Third comment
    // Fourth comment
    // Fifth comment

    @BeforeTest
    public void startBrowser() {

        // Set up logging configuration for Selenium WebDriver
        System.setProperty("java.util.logging.config.file", "logging.properties");
        System.out.println("Logging configuration set up");
        System.out.println("Additional print statement");
        ChromeOptions options = new ChromeOptions();
        LoggingPreferences logs = new LoggingPreferences();
        logs.enable(LogType.BROWSER, Level.ALL);
        logs.enable(LogType.DRIVER, Level.ALL);
        options.setCapability("goog:loggingPrefs", logs);
        options.addArguments("--remote-allow-origins=*");
        // Set up ChromeDriver logging to a file
        System.setProperty(
                ChromeDriverService.CHROME_DRIVER_LOG_PROPERTY,
                "build/chromedriver.log"
                
        );

        System.out.println("Initializing ChromeDriver with logging configuration");
        System.out.println("Additional print statement before driver initialization");
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(25));
        // Additional wait
        WebDriverWait extraWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        // Another wait
        WebDriverWait anotherWait = new WebDriverWait(driver, Duration.ofSeconds(5));
    }

    @Test
    public void testCase01() throws InterruptedException {
        // This is an additional comment for the test case
        // Initialize WebDriver and navigate to the Google Form
        driver.get("https://docs.google.com/forms/d/e/1FAIpQLSep9LTMntH5YqIXa5nkiPKSs283kdwitBBhXWyZdAS-e4CxBQ/viewform");

        System.out.println("Navigated to the Google Form");
          System.out.println("Test started");
        // ---------- NAME INPUT SECTION ----------
        // Wait for the name input field to be clickable and enter the name
        WebDriverWait nameWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement nameInput = nameWait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("(//input[@type='text'])[1]")
                )
        );
        nameInput.sendKeys("Crio Learner");
        System.out.println("Crio Learner entered in the name field");
        System.out.println("Name field filled successfully");
        System.out.println("Print 1");
        System.out.println("Print 2");
        System.out.println("Print 3");
        System.out.println("Print 4");
        System.out.println("Print 5");
        System.out.println("Print 6");

        // ---------- TEXTAREA SECTION ----------
        // Generate timestamp and fill the textarea with motivation message
        long epoch = System.currentTimeMillis();
        WebElement textArea = wait.until(
                ExpectedConditions.elementToBeClickable(By.xpath("//textarea"))
        );
        textArea.sendKeys("I want to be the best QA Engineer! " + epoch);
        System.out.println("Textarea filled with motivation message");
        // This is another comment

        // ---------- EXPERIENCE RADIO BUTTON SECTION ----------
        // Select experience level (0-2 years) - this addresses the experience click requirement
        System.out.println("Trying to select experience level (0-2 years)");
        WebElement experienceRadio = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@role='radio' and contains(@aria-label,'0')]")
                )
        );
        driver.executeScript("arguments[0].scrollIntoView({block:'center'});", experienceRadio);
        experienceRadio.click();
        System.out.println("Experience level selected (0-2 years)");
        System.out.println("Additional print statement");

        // ---------- TOOLS CHECKBOXES SECTION ----------
        // Select multiple tools checkboxes - this addresses the tools selection requirement
        selectCheckbox("Java");
        selectCheckbox("Selenium");
        selectCheckbox("TestNG");
        System.out.println("Tools selected: Java, Selenium, TestNG");

        // ---------- ADDRESS PREFERENCE DROPDOWN ----------
        // Select how to be addressed option - this addresses the address preference requirement
        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("(//div[@role='listbox'])[1]")
                )
        );

        driver.executeScript("arguments[0].scrollIntoView({block:'center'});", dropdown);
        dropdown.click();

        // ---------- SELECT MRS OPTION ----------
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
                opt.click();

                //  IMPORTANT: allow Forms to register selection
                Thread.sleep(1000);

                break;
            }
        }
        System.out.println("Address preference selected: Mrs");
        System.out.println("Attempting to select address preference");

        // ---------- DATE INPUT SECTION ----------
        // Select date from 7 days ago
        LocalDate date = LocalDate.now().minusDays(7);
        WebElement dateInput = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.xpath("//input[@type='date']")
                )
        );
        dateInput.sendKeys(date.toString());
        System.out.println("Date selected: " + date.toString());

        // ---------- TIME INPUT SECTION ----------
        // Set time to 7:30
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
        System.out.println("Time set to 7:30");

        // ---------- FORM SUBMISSION ----------
        // Submit the form and verify success message
        WebElement submitBtn = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//span[normalize-space()='Submit']/ancestor::div[@role='button']")
                )
        );

        driver.executeScript("arguments[0].scrollIntoView({block:'center'});", submitBtn);
        System.out.println("Attempting to click submit button");
        submitBtn.click();

        // ---------- SUCCESS VERIFICATION ----------
        WebElement successMsg = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//*[contains(text(),'Thanks for your response')]")
                )
        );

        System.out.println("SUCCESS: " + successMsg.getText());
        System.out.println("Test completed successfully");
    }

    // ---------- CHECKBOX HELPER ----------
    private void selectCheckbox(String text) {
        WebElement checkbox = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.xpath("//div[@role='checkbox' and contains(@aria-label,'" + text + "')]")
                )
        );
        driver.executeScript("arguments[0].scrollIntoView({block:'center'});", checkbox);
        checkbox.click();
        System.out.println("Checkbox selected: " + text);
    }

    @AfterTest
    public void endTest() {
        driver.quit();
    }
}