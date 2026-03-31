package tests;

import com.aventstack.extentreports.*;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.microsoft.playwright.*;
import org.testng.Assert;
import org.testng.annotations.*;
import pages.LoginPage;
import java.nio.file.Paths;

public class LoginTestWithReport {

    Playwright playwright;
    Browser browser;
    Page page;
    LoginPage loginPage;

    // Extent Report setup
    ExtentReports extent;
    ExtentTest test;

    @BeforeSuite
    public void setupReport() {
        ExtentSparkReporter spark = new ExtentSparkReporter("reports/TestReport.html");
        spark.config().setReportName("Login Test Report");
        spark.config().setDocumentTitle("QA Report");
        extent = new ExtentReports();
        extent.attachReporter(spark);
    }

    @BeforeMethod
    public void setup() {
        playwright = Playwright.create();
        browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)
        );
        page = browser.newPage();
        loginPage = new LoginPage(page);
    }

    @Test
    public void testValidLogin() {
        test = extent.createTest("Valid Login Test");

        loginPage.navigate();
        loginPage.login("student", "Password123");

        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/validLogin.png")));

        Assert.assertTrue(
                loginPage.getUrl().contains("logged-in-successfully")
        );

        test.pass("✅ Valid Login Test Passed!");
    }

    @Test
    public void testInvalidLogin() {
        test = extent.createTest("Invalid Login Test");

        loginPage.navigate();
        loginPage.login("wronguser", "wrongpass");

        page.screenshot(new Page.ScreenshotOptions()
                .setPath(Paths.get("screenshots/invalidLogin.png")));

        Assert.assertTrue(loginPage.isErrorVisible());

        test.pass("✅ Invalid Login Test Passed!");
    }

    @AfterMethod
    public void teardown() {
        browser.close();
        playwright.close();
    }

    @AfterSuite
    public void teardownReport() {
        extent.flush();
        System.out.println("✅ Report generated: reports/TestReport.html");
    }
}