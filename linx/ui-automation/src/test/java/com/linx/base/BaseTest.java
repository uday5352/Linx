package com.linx.base;

import com.microsoft.playwright.*;
import org.testng.annotations.*;
import org.testng.ITestResult;
import org.testng.Reporter;

import java.nio.file.Paths;
import java.nio.file.Files;
import java.util.logging.Logger;
import com.linx.utils.ConfigReader;

public class BaseTest {

    protected Playwright playwright;
    protected Browser browser;
    protected BrowserContext context;
    protected Page page;

    protected static final Logger logger =
        Logger.getLogger(BaseTest.class.getName());

    @BeforeMethod
    public void setUp() {

        logger.info("Launching browser");

        playwright = Playwright.create();
        browser = playwright.chromium().launch(
    new BrowserType.LaunchOptions()
        .setHeadless(
            Boolean.parseBoolean(
                ConfigReader.getProperty("headless")
            )
        )
);
        context = browser.newContext();
        page = context.newPage();

        logger.info("Browser launched successfully");
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {

        try {

            if (result.getStatus() == ITestResult.FAILURE
                    && page != null) {

                Files.createDirectories(
                    Paths.get("target/screenshots")
                );

                String filePath = "target/screenshots/"
                    + result.getName() + "_"
                    + System.currentTimeMillis() + ".png";

                page.screenshot(
                    new Page.ScreenshotOptions()
                        .setPath(Paths.get(filePath))
                        .setFullPage(true)
                );

                logger.severe("Test failed: " + result.getName());
                logger.info("Screenshot saved: " + filePath);

                Reporter.log("Screenshot saved: " + filePath, true);

            } else if (result.getStatus() == ITestResult.SUCCESS) {

                logger.info("Test passed: " + result.getName());
            }

        } catch (Exception e) {

            logger.warning(
                "Screenshot capture failed: " + e.getMessage()
            );

        } finally {

            if (context != null) {
                context.close();
            }

            if (browser != null) {
                browser.close();
            }

            if (playwright != null) {
                playwright.close();
            }

            logger.info("Browser closed");
        }
    }
}