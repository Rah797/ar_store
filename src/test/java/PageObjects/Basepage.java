
package PageObjects;
import java.io.File;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class Basepage {

    // Normal WebDriver variable
    public  WebDriver driver;

    public Logger logger;
    public Properties p;

    // Shared browser sessions
    private static Map<String, WebDriver> drivers =
            new ConcurrentHashMap<>();

    public Basepage() {
    }

    @BeforeClass(groups ={"Sanity" , "Regression" , "Master"})
    @Parameters({"os", "browser"})
    public void setup(String os, String br) throws IOException {

        logger = LogManager.getLogger(this.getClass());

        FileReader file = new FileReader(
                "./src//test//resources//config.properties"
        );

        p = new Properties();
        p.load(file);
        file.close();

        String browserName = br.trim().toLowerCase();

        try {

            logger.info("Test execution started");
            logger.info("Operating System: {}", os);
            logger.info("Selected Browser: {}", browserName);

            // Check whether browser already exists
       synchronized (drivers) {

    driver = drivers.get(browserName);

    // Check whether existing browser session is active
    if (driver != null) {

        try {
            driver.getWindowHandles();

            logger.info("Existing browser session is active");

        } catch (WebDriverException e) {

            logger.warn("Old browser session is closed. Launching new browser.");

            drivers.remove(browserName);
            driver = null;
        }
    }

    // Launch browser if no active session exists
    if (driver == null) {

        logger.info("Launching new {} browser", browserName);

                    switch (browserName) {

                        case "chrome": {

                            ChromeOptions options = new ChromeOptions();

                            Map<String, Object> prefs = new HashMap<>();

                            prefs.put("credentials_enable_service", false);
                            prefs.put("profile.password_manager_enabled", false);
                            prefs.put("profile.password_manager_leak_detection", false);

                            options.setExperimentalOption("prefs", prefs);

                            options.addArguments("--disable-notifications");
                            options.addArguments("--start-maximized");

                            driver = new ChromeDriver(options);

                            break;
                        }

                        case "edge":

                            driver = new EdgeDriver();
                            break;

                        case "firefox":

                            driver = new FirefoxDriver();
                            break;

                        default:

                            throw new IllegalArgumentException(
                                    "Invalid browser name: " + br
                            );
                    }

                    // Save browser session
                    drivers.put(browserName, driver);

                    logger.info("{} browser launched successfully",
                            browserName);

                    driver.manage().deleteAllCookies();

                    driver.manage().timeouts()
                            .implicitlyWait(Duration.ofSeconds(30));

                    driver.manage().window().maximize();

                    driver.get(p.getProperty("appURL"));

                    logger.info("OrangeHRM login page opened successfully");

                } else {

                    logger.info("Reusing existing {} browser session",
                            browserName);
                }
            }

        } catch (Exception e) {

            logger.error("Browser setup failed", e);

            throw e;
        }
    }

    public String captureScreen(String testName) throws IOException {
    String timeStamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());

    File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
    File target = new File(System.getProperty("user.dir") + File.separator
            + "screenshots" + File.separator + testName + "_" + timeStamp + ".png");

    Files.createDirectories(target.getParentFile().toPath());
    Files.copy(source.toPath(), target.toPath(), StandardCopyOption.REPLACE_EXISTING);

    return target.getAbsolutePath();
}

    

    @AfterClass(groups ={"Sanity" , "Regression" , "Master"})
    public void teardown() {

         logger.info("Test class execution completed");

}

@AfterSuite(alwaysRun = true)
public void closeBrowser() {

    logger.info("Closing all browser sessions");

    synchronized (drivers) {

        for (Map.Entry<String, WebDriver> entry : drivers.entrySet()) {

            try {

                logger.info("Closing {} browser", entry.getKey());

                entry.getValue().quit();

            } catch (Exception e) {

                logger.error("Error closing browser", e);
            }
        }

        drivers.clear();
    }

    driver = null;

    logger.info("All browser sessions closed");
}
}
